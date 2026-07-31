package com.example.melony.melonday.service.impl;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.melony.melonday.dto.MelonDTO;
import com.example.melony.melonday.entity.Melon;
import com.example.melony.melonday.mapper.MelonMapper;
import com.example.melony.melonday.service.MelonService;
import com.example.melony.melonday.vo.MelonVO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 瓜类业务实现类
 *
 * @Slf4j：Lombok注解，生成日志对象 log
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MelonServiceImpl implements MelonService {

    /** 瓜类数据访问对象 */
    private final MelonMapper melonMapper;

    /**
     * Jackson JSON解析器：用于将数据库中的JSON字符串转换为Java对象
     * ObjectMapper是线程安全的，可以定义为成员变量
     */
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 分页查询瓜类列表
     *
     * 查询条件动态拼接：
     *   - categoryId不为空时，筛选分类
     *   - season不为空时，筛选季节
     *   - keyword不为空时，按名称模糊搜索
     *
     * 排序：按创建时间降序（最新的在前面）
     */
    @Override
    public Page<MelonVO> getPage(Integer page, Integer size, Integer categoryId, String season, String keyword) {
        // 1. 构建查询条件
        LambdaQueryWrapper<Melon> wrapper = new LambdaQueryWrapper<>();

        // 条件1：分类ID（eq = equal，等于）
        wrapper.eq(categoryId != null, Melon::getCategoryId, categoryId);

        // 条件2：季节（eq）
        wrapper.eq(season != null && !season.isEmpty(), Melon::getSeason, season);

        // 条件3：关键词搜索（like = 模糊匹配，%keyword%）
        wrapper.like(keyword != null && !keyword.isEmpty(), Melon::getName, keyword);

        // 排序：按创建时间降序
        wrapper.orderByDesc(Melon::getCreateTime);

        // 2. 执行分页查询
        // MyBatis-Plus会自动生成 SELECT ... LIMIT offset, size 语句
        Page<Melon> melonPage = melonMapper.selectPage(new Page<>(page, size), wrapper);

        // 3. 将Entity列表转换为VO列表
        // 使用Stream流操作：每个Entity调用convertToVO方法
        Page<MelonVO> voPage = new Page<>();
        voPage.setRecords(melonPage.getRecords().stream()
                .map(this::convertToVO)           // Entity → VO
                .collect(Collectors.toList()));   // 收集为List
        voPage.setTotal(melonPage.getTotal());    // 总条数
        voPage.setCurrent(melonPage.getCurrent()); // 当前页
        voPage.setSize(melonPage.getSize());       // 每页大小

        return voPage;
    }

    /**
     * 获取瓜类详情
     *
     * 功能：
     *   1. 查询瓜类信息
     *   2. 浏览次数+1（每次查看详情都会增加）
     */
    @Override
    public MelonVO getDetail(Integer id) {
        // 1. 根据ID查询
        Melon melon = melonMapper.selectById(id);

        // 2. 如果不存在，抛出异常（全局异常处理器会捕获并返回给前端）
        if (melon == null) {
            throw new RuntimeException("瓜类不存在");
        }

        // 3. 浏览次数+1
        melon.setViewCount(melon.getViewCount() + 1);
        melonMapper.updateById(melon);

        // 4. 转换为VO返回
        return convertToVO(melon);
    }

    /**
     * 新增瓜类
     *
     * 使用Hutool的BeanUtil.copyProperties复制属性
     * 注意：DTO和Entity字段名要一致才能复制
     */
    @Override
    public void save(MelonDTO dto) {
        Melon melon = new Melon();
        // 将DTO的属性复制到Entity（同名字段自动匹配）
        BeanUtil.copyProperties(dto, melon);
        // 初始浏览次数为0
        melon.setViewCount(0);
        // 处理空字符串 - MySQL JSON 列不接受空字符串
        if (melon.getNutrition() != null && melon.getNutrition().isEmpty()) {
            melon.setNutrition(null);
        }
        if (melon.getImages() != null && melon.getImages().isEmpty()) {
            melon.setImages(null);
        }
        // 插入数据库
        melonMapper.insert(melon);
    }

    /**
     * 更新瓜类
     */
    @Override
    public void update(Integer id, MelonDTO dto) {
        // 1. 检查是否存在
        Melon melon = melonMapper.selectById(id);
        if (melon == null) {
            throw new RuntimeException("瓜类不存在");
        }

        // 2. 复制DTO属性到Entity（覆盖同名属性）
        BeanUtil.copyProperties(dto, melon);

        // 处理空字符串 - MySQL JSON 列不接受空字符串
        if (melon.getNutrition() != null && melon.getNutrition().isEmpty()) {
            melon.setNutrition(null);
        }
        if (melon.getImages() != null && melon.getImages().isEmpty()) {
            melon.setImages(null);
        }

        // 3. 更新数据库
        melonMapper.updateById(melon);
    }

    /**
     * 删除瓜类
     */
    @Override
    public void delete(Integer id) {
        melonMapper.deleteById(id);
    }

    /**
     * 随机获取N条瓜类
     *
     * MySQL语法：ORDER BY RAND() LIMIT N
     * 注意：RAND()函数在数据量大的时候性能较差
     */
    @Override
    public List<MelonVO> getRandomList(Integer count) {
        LambdaQueryWrapper<Melon> wrapper = new LambdaQueryWrapper<>();
        // last()方法会直接拼接到SQL末尾（需要谨慎使用，防止SQL注入）
        // 但这里是固定写法，安全
        wrapper.last("ORDER BY RAND() LIMIT " + count);

        // 查询并转换为VO
        return melonMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 将Entity转换为VO
     *   - Entity存的是JSON字符串（方便存数据库）
     *   - VO需要的是对象（方便前端展示）
     * @param melon 实体对象
     * @return 视图对象
     */
    private MelonVO convertToVO(Melon melon) {
        // 1. 创建VO对象，复制同名属性（忽略类型不匹配的JSON字段）
        MelonVO vo = new MelonVO();
        BeanUtil.copyProperties(melon, vo, "nutrition", "images");

        // 2. 解析 nutrition（JSON字符串 → Map）
        //    数据库存的是：{"calories": 30, "vitaminC": 8.1}
        //    前端需要的是：{calories: 30, vitaminC: 8.1}
        if (melon.getNutrition() != null && !melon.getNutrition().isEmpty()) {
            try {
                // 将JSON字符串解析为Map对象
                Map<String, Object> nutritionMap = objectMapper.readValue(
                        melon.getNutrition(),
                        new TypeReference<Map<String, Object>>() {}
                );
                vo.setNutrition(nutritionMap);
            } catch (Exception e) {
                // 解析失败时记录日志，返回空Map
                log.warn("解析 nutrition JSON 失败: {}", melon.getNutrition());
                vo.setNutrition(new HashMap<>());
            }
        } else {
            vo.setNutrition(new HashMap<>());
        }

        // 3. 解析 images（JSON字符串 → List）
        //    数据库存的是：["/img/1.jpg", "/img/2.jpg"]
        //    前端需要的是：["/img/1.jpg", "/img/2.jpg"]
        if (melon.getImages() != null && !melon.getImages().isEmpty()) {
            try {
                // 将JSON字符串解析为List对象
                List<String> imageList = objectMapper.readValue(
                        melon.getImages(),
                        new TypeReference<List<String>>() {}
                );
                vo.setImages(imageList);
            } catch (Exception e) {
                log.warn("解析 images JSON 失败: {}", melon.getImages());
                vo.setImages(new ArrayList<>());
            }
        } else {
            vo.setImages(new ArrayList<>());
        }

        return vo;
    }
}