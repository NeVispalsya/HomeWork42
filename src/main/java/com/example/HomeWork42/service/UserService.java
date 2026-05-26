package com.example.HomeWork42.service;

import java.util.ArrayList;
import java.util.List;
import com.example.HomeWork42.entity.Post;
import com.example.HomeWork42.entity.User;
import com.example.HomeWork42.repository.PostRepository;
import com.example.HomeWork42.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    @Transactional
    public Long createUser(String name, String email){
        User user = new User().setName(name).setEmail(email);
        return userRepository.save(user).getId();
    }
    @Transactional
    public Long createUserWithPost(String name, String email, String title, String content) {
        User user = new User().setName(name).setEmail(email);
        User savedUser = userRepository.save(user);
        Post post = new Post()
                .setTitle(title)
                .setContent(content)
                .setUser(savedUser);
        postRepository.save(post);
        return savedUser.getId();
    }
    public User findByName(String name){
        Optional<User> user = userRepository.findByName(name);
        if (user.isEmpty()){
            throw new RuntimeException("Not found user by name "+name);
        }else{
            return user.get();
        }
    }
    public List<User> findAllUserByDomainEmail(String domain){
        return userRepository.findByEmailEndingWith(domain);
    }
    public List<Post> findAllPostByUserId(Long id){
        return postRepository.findAllByUserId(id);
    }
}
