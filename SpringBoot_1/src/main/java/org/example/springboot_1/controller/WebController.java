// package org.example.springboot_1.controller;

package org.example.springboot_1.controller;

import org.example.springboot_1.common.AuthAccess;
import org.example.springboot_1.common.Result;
import org.example.springboot_1.entity.User;
import org.example.springboot_1.exception.ServiceException;
import org.example.springboot_1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebController {

    @Autowired
    private UserService userService;

    @AuthAccess
    @GetMapping("/")
    public Result hello(){
        return Result.success("success");
    }

    /**
     * 登录接口
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user){
        if(user.getUsername() == null || user.getUsername().isEmpty() ||
                user.getPassword() == null || user.getPassword().isEmpty()){
            return Result.error("数据输入不合法");
        }
        try {
            user = userService.login(user);
            return Result.success(user);
        } catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }

    /**
     * 注册接口
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user){
        if(user.getUsername() == null || user.getUsername().isEmpty() ||
                user.getPassword() == null || user.getPassword().isEmpty()){
            return Result.error("数据输入不合法");
        }
        try {
            user = userService.register(user);
            return Result.success(user);
        } catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }

    /**
     * 重置密码
     */
    @AuthAccess
    @PutMapping("/password")
    public Result password(@RequestBody User user){
        if(user.getUsername() == null || user.getUsername().isEmpty() ||
                user.getPhone() == null || user.getPhone().isEmpty()){
            return Result.error("数据输入不合法");
        }
        try {
            userService.resetPassword(user);
            return Result.success("密码已重置为 123");
        } catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }
}
