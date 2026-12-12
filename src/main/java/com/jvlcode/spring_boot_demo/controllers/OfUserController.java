package com.jvlcode.spring_boot_demo.controllers;

import com.jvlcode.spring_boot_demo.entity.OfUsersEntity;
import com.jvlcode.spring_boot_demo.entity.UserEntity;
import com.jvlcode.spring_boot_demo.repository.OfUserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ofusers")
public class OfUserController {
    private OfUserRepository ofUserRepository;
    private PasswordEncoder passwordEncoder;
    public OfUserController(OfUserRepository ofUserRepository,PasswordEncoder passwordEncoder) {
        this.ofUserRepository = ofUserRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @GetMapping
    @Cacheable(cacheNames = "ofUsers", key = "'all'")
    public List<OfUsersEntity> getAllOfUsers() {
       return ofUserRepository.findAll();
    }

    @PostMapping
    @CacheEvict(cacheNames = "ofUsers", allEntries = true)
    public OfUsersEntity saveOfUser(@RequestBody OfUsersEntity ofUsersEntity) {
        ofUsersEntity.setPassword(passwordEncoder.encode(ofUsersEntity.getPassword()));
        return ofUserRepository.save(ofUsersEntity);
    }

    @GetMapping("/{id}")
    @Cacheable(cacheNames = "ofUsers", key = "#id")
    public OfUsersEntity getUserById(@PathVariable Long id) {
        return ofUserRepository.findById(id).orElseThrow();
    }
}
