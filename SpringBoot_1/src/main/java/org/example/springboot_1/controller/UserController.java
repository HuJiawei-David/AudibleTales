// UserController.java
package org.example.springboot_1.controller;

import org.example.springboot_1.common.Result;
import org.example.springboot_1.exception.ServiceException;
import org.example.springboot_1.entity.User;
import org.example.springboot_1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 添加用户
     */
    @PostMapping("/add")
    public Result add(@RequestBody User user){
        try {
            userService.insertUser(user);
        } catch (Exception e){
            if (e instanceof ServiceException) {
                return Result.error(e.getMessage());
            } else {
                return Result.error("系统错误");
            }
        }
        return Result.success();
    }

    /**
     * 更新用户
     */
    @PutMapping("/update")
    public Result update(@RequestBody User user){
        System.out.println("Received user update: " + user);
        try {
            userService.updateUser(user);
            return Result.success("更新成功");
        } catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除单个用户
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable String id){
        try {
            userService.deleteUser(id);
            return Result.success();
        } catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }

    /**
     * 批量删除用户
     */
    @DeleteMapping("/delete/batch")
    public Result batchDelete(@RequestBody List<String> ids){
        try {
            userService.batchDeleteUser(ids);
            return Result.success();
        } catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询所有用户（仅管理员可见）
     */
    @GetMapping("/select/all")
    public Result selectAll(@RequestAttribute("currentUser") User currentUser){
        if(currentUser == null || !"admin".equals(currentUser.getRole())){
            throw new ServiceException("401", "无权限访问");
        }
        List<User> list = userService.selectAll();
        return Result.success(list);
    }

    /**
     * 根据 ID 查询用户
     */
    @GetMapping("/selectId/{id}")
    public Result selectId(@PathVariable String id){
        User user = userService.selectId(id);
        return Result.success(user);
    }

    /**
     * 根据姓名查询用户
     */
    @GetMapping("/selectName/{name}")
    public Result selectName(@PathVariable String name){
        List<User> users = userService.selectName(name);
        return Result.success(users);
    }
}

