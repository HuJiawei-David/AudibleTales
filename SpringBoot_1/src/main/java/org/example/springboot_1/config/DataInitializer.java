// package org.example.springboot_1.config;

package org.example.springboot_1.config;

import org.example.springboot_1.entity.User;
import org.example.springboot_1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        String adminUsername = "admin";
        String adminPassword = "admin";
        String adminRole = "admin";

        // 检查是否存在管理员用户
        User admin = userRepository.findByUsername(adminUsername);
        if(admin == null){
            // 创建新的管理员用户
            admin = new User();
            admin.setUsername(adminUsername);
            admin.setPassword(adminPassword); // 注意：在生产环境中，请使用加密密码
            admin.setName("Administrator");
            admin.setPhone("00000000000");
            admin.setEmail("admin@example.com");
            admin.setAddress("Admin Address");
            admin.setAvatar(""); // 可以设置默认头像 URL
            admin.setRole(adminRole);
            admin.setToken(""); // 需要在登录后生成
            userRepository.save(admin);
            System.out.println("默认管理员用户已创建：username=admin, password=admin");
        } else {
            System.out.println("管理员用户已存在");
        }
    }
}
