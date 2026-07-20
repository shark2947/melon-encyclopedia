package com.example.melony.melonday.controller;
import com.example.melony.melonday.common.Result;
import com.example.melony.melonday.service.MelonService;
import com.example.melony.melonday.vo.MelonVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 瓜类前端控制器
 *
 * 提供前端页面调用的公开接口
 * 所有接口都不需要登录权限（公开访问）
 *
 * 根路径：/api/melons
 */
@RestController
@RequestMapping("/api/melons")
@RequiredArgsConstructor
public class MelonController {
    private final MelonService melonService;

    /**
     * 分页查询瓜类列表
     *
     * 请求方式：GET
     * 请求路径：/api/melons/page
     *
     * 请求参数（Query String）：
     *   ?page=1         当前页码（默认1）
     *   &size=10        每页条数（默认10）
     *   &categoryId=1   分类ID筛选（可选）
     *   &season=夏季     季节筛选（可选）
     *   &keyword=麒麟    关键词搜索（可选）
     *
     * 返回：分页数据
     */
    @GetMapping("/page")
    public Result<?> getPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String season,
            @RequestParam(required = false) String keyword) {

        return Result.success(melonService.getPage(page, size, categoryId, season, keyword));
    }

    /**
     * 获取瓜类详情
     *
     * 请求方式：GET
     * 请求路径：/api/melons/{id}
     *
     * 示例：/api/melons/1  → 查询ID为1的瓜类
     *
     * 功能：自动增加浏览次数
     *
     * @param id 瓜类ID（路径变量）
     * @return 瓜类详情
     */
    @GetMapping("/{id}")
    public Result<MelonVO> getDetail(@PathVariable Integer id) {
        return Result.success(melonService.getDetail(id));
    }

    /**
     * 随机获取推荐瓜类
     *
     * 请求方式：GET
     * 请求路径：/api/melons/random
     *
     * 用途：首页"今日推荐"模块
     *
     * @param count 获取条数（默认6条）
     * @return 随机瓜类列表
     */
    @GetMapping("/random")
    public Result<List<MelonVO>> getRandom(@RequestParam(defaultValue = "6") Integer count) {
        return Result.success(melonService.getRandomList(count));
    }
}