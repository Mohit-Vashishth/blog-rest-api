package com.blogapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentDTO {
    private Long id;

    @NotBlank(message = "Comment content cannot be empty")
    private String content;

    private Long userId;
    private String userName;
    private Long postId;
    private LocalDateTime createdAt;
}
