package com.example.melony.melonday.config;
import com.example.melony.melonday.entity.User;
import com.example.melony.melonday.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 管理员账号初始化器
 * 实现 CommandLineRunner：项目启动完成后自动执行 run() 方法
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) throws Exception {
        // 检查数据库中是否已存在管理员账号
        Long adminCount = userMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<User>()
                        .eq(User::getUsername, "admin")
        );

        if (adminCount == 0) {
            // 不存在则创建
            User admin = new User();
            admin.setUsername("admin");
            // 密码：admin123 使用BCrypt加密
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setNickname("系统管理员");
            admin.setRole("ADMIN");
            admin.setStatus(1);  // 启用

            userMapper.insert(admin);
            log.info("✅ 默认管理员账号创建成功：admin / admin");
        } else {
            log.info("ℹ️ 管理员账号已存在，跳过初始化");
        }
    }
}