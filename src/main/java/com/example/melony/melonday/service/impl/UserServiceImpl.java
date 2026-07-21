package com.example.melony.melonday.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.melony.melonday.entity.User;
import com.example.melony.melonday.mapper.UserMapper;
import com.example.melony.melonday.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类，提供用户登录、查询等业务逻辑的具体实现
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    /**
     * 用户登录验证
     *
     * @param username 用户名
     * @param password 明文密码
     * @return 登录成功返回用户对象，失败返回 null
     */
    @Override
    public User login(String username,String password){
        User user=getByUsername(username);
        if (user!=null&&passwordEncoder.matches(password,user.getPassword())){
            return user;
        }
        return null;
    }

    /**
     * 根据用户名查询用户信息
     *
     * @param username 用户名
     * @return 匹配的用户对象，若不存在则返回 null
     */
    @Override
    public User getByUsername(String username){
        LambdaQueryWrapper<User> queryWrapper=new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername,username);
        return userMapper.selectOne(queryWrapper);
    }

    /**
     * 判断用户名是否已存在
     *
     * @param username 用户名
     * @return 如果用户存在返回 true，否则返回 false
     */
    @Override
    public boolean existsByUsername(String username){
        return getByUsername(username)!=null;
    }

    /**
     * 用户注册
     *
     * @param username 用户名
     * @param password 明文密码
     * @param nickname 昵称
     * @return 注册成功返回用户对象，失败返回 null
     */
    @Override
    public User register(String username, String password, String nickname) {
        if (existsByUsername(username)) {
            return null;
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setNickname(nickname != null && !nickname.isEmpty() ? nickname : username);
        user.setRole("USER");
        user.setStatus(1);
        user.setAvatar("");
        userMapper.insert(user);
        return user;
    }
}
