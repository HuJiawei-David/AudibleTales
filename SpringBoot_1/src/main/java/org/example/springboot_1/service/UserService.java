// package org.example.springboot_1.service;

package org.example.springboot_1.service;

import org.example.springboot_1.entity.User;
import org.example.springboot_1.exception.ServiceException;
import org.example.springboot_1.repository.UserRepository;
import org.example.springboot_1.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenUtils tokenUtils;

    /**
     * 插入用户
     */
    public void insertUser(User user){
        if(userRepository.existsByUsername(user.getUsername())){
            throw new ServiceException("用户名已存在");
        }
        userRepository.save(user);
    }

    /**
     * 更新用户信息
     */
    public void updateUser(User user) {
        Optional<User> existingUserOpt = userRepository.findById(user.getId());
        if(!existingUserOpt.isPresent()){
            throw new ServiceException("用户不存在");
        }
        User existingUser = existingUserOpt.get();
        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());
        existingUser.setName(user.getName());
        existingUser.setPhone(user.getPhone());
        existingUser.setEmail(user.getEmail());
        existingUser.setAddress(user.getAddress());
        existingUser.setAvatar(user.getAvatar());
        existingUser.setRole(user.getRole());
        existingUser.setToken(user.getToken());
        userRepository.save(existingUser);
    }

    /**
     * 删除单个用户
     */
    public void deleteUser(String id) { // 改用 String 作为 ID 类型
        if(!userRepository.existsById(id)){
            throw new ServiceException("用户不存在");
        }
        userRepository.deleteById(id);
    }

    /**
     * 批量删除用户
     */
    public void batchDeleteUser(List<String> ids) {
        userRepository.deleteAllById(ids);
    }

    /**
     * 查询所有用户
     */
    public List<User> selectAll() {
        return userRepository.findAll();
    }

    /**
     * 根据 ID 查询用户
     */
    public User selectId(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ServiceException("用户不存在"));
    }

    /**
     * 根据姓名查询用户
     */
    public List<User> selectName(String name) {
        return userRepository.findByName(name);
    }

    /**
     * 登录功能
     */
    public User login(User user) {
        User dbUser = userRepository.findByUsername(user.getUsername());
        if(dbUser == null){
            throw new ServiceException("账号不存在");
        }
        if(!user.getPassword().equals(dbUser.getPassword())){
            throw new ServiceException("用户名或密码错误");
        }
        if (dbUser.getId() == null || dbUser.getId().isEmpty()) {
            throw new ServiceException("用户 ID 为空，无法生成 Token");
        }
        String token = tokenUtils.createToken(dbUser.getId(), dbUser.getRole()); // 调用实例方法
        dbUser.setToken(token);
        userRepository.save(dbUser);
        return dbUser;
    }

    /**
     * 注册功能
     */
    public User register(User user) {
        User dbUser = userRepository.findByUsername(user.getUsername());
        if(dbUser != null){
            throw new ServiceException("用户名已存在");
        }
        user.setName(user.getUsername());
        userRepository.save(user);
        return user;
    }

    /**
     * 重置密码
     */
    public void resetPassword(User user) {
        User dbUser = userRepository.findByUsername(user.getUsername());
        if(dbUser == null){
            throw new ServiceException("账号不存在");
        }
        if(!user.getPhone().equals(dbUser.getPhone())){
            throw new ServiceException("验证错误");
        }
        dbUser.setPassword("123"); // 将密码重置为 "admin"
        userRepository.save(dbUser);
    }
}
