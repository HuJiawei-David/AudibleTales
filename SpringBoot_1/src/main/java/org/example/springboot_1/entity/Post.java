// Post.java
package org.example.springboot_1.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "post")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Post {
    @Id
    @JsonSerialize(using = ToStringSerializer.class)
    private String id; // 类型为 String
    private String title;
    private String description; // 新增描述字段
    private String audioFileId;  // 新增音频文件在 GridFS 中的 ID
}
