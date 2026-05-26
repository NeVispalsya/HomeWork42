package com.example.HomeWork42.controller;

import com.example.HomeWork42.dto.UserCreateRequest;
import com.example.HomeWork42.dto.UserWithPostRequest;
import com.example.HomeWork42.entity.Post;
import com.example.HomeWork42.entity.User;
import com.example.HomeWork42.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blog")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/users")
    public Long createUser(@RequestBody UserCreateRequest request) {
        return userService.createUser(request.getName(), request.getEmail());
    }

    @PostMapping("/users-with-post")
    public Long createUserAndPost(@RequestBody UserWithPostRequest request) {
        return userService.createUserWithPost(
                request.getName(),
                request.getEmail(),
                request.getTitle(),
                request.getContent()
        );
    }
    @GetMapping("/users/by-name/{name}")
    public User findUserByName(@PathVariable String name) {
        return userService.findByName(name);
    }

    @GetMapping("/users/by-domain")
    public List<User> findAllByEmail(@RequestParam String domain) {
        return userService.findAllUserByDomainEmail(domain);
    }
    @GetMapping("/users/{id}/posts")
    public List<Post> findPostsByUserId(@PathVariable Long id) {
        return userService.findAllPostByUserId(id);
    }
}


