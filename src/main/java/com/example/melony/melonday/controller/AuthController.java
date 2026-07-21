package com.example.melony.melonday.controller;
import com.example.melony.melonday.common.Result;
import com.example.melony.melonday.dto.LoginDTO;
import com.example.melony.melonday.dto.RegisterDTO;
import com.example.melony.melonday.entity.User;
import com.example.melony.melonday.security.JwtUtils;
import com.example.melony.melonday.service.UserService;
import com.example.melony.melonday.vo.LoginVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        User user = userService.login(dto.getUsername(), dto.getPassword());
        if (user == null)
            return Result.error("用户名或密码错误");
        if (user.getStatus() == 0)
            return Result.error("账号已禁用");

        String token = jwtUtils.generateToken(user.getId(), user.getUsername(), user.getRole());
        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setNickname(user.getNickname());
        vo.setRole(user.getRole());
        vo.setAvatar(user.getAvatar());
        return Result.success(vo);
    }

    @PostMapping("/register")
    public Result<String> register(@Valid @RequestBody RegisterDTO dto) {
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            return Result.error("两次输入的密码不一致");
        }
        User user = userService.register(dto.getUsername(), dto.getPassword(), dto.getNickname());
        if (user == null) {
            return Result.error("用户名已存在");
        }
        return Result.success("注册成功，请登录");
    }
}
