// package org.example.springboot_1.repository;

package org.example.springboot_1.repository;

import org.example.springboot_1.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    User findByUsername(String username);
    boolean existsByUsername(String username);
    List<User> findByName(String name);
}
