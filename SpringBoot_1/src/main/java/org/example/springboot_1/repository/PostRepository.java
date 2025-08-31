package org.example.springboot_1.repository;

import org.bson.types.ObjectId;
import org.example.springboot_1.entity.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends MongoRepository<Post, String> {
}
