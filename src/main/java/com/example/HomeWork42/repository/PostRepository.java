package com.example.HomeWork42.repository;

import com.example.HomeWork42.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PostRepository extends JpaRepository<Post,Long>{
    List<Post> findAllByUserId(Long id);
}
