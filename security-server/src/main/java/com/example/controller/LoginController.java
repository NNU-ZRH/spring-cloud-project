package com.example.controller;

import com.example.pojo.Result;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zrh
 * @version 1.0.0
 * @title LoginController
 * @description <>
 * @create 2026/1/13 22:41
 **/
@RestController
@RequestMapping("/user")
@Tag(name = "用户登录接口")
public class LoginController {
    @GetMapping("/login")
    public Result<String> login() {
        return Result.success("登录成功");
    }
}
