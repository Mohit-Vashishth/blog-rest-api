package com.blogapi.repository;

import com.blogapi.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    Page<Post> findByCategoryId(Long categoryId, Pageable pageable);
    List<Post> findByCategoryId(Long categoryId);
    Page<Post> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    List<Post> findByTitleContainingIgnoreCase(String title);
}
