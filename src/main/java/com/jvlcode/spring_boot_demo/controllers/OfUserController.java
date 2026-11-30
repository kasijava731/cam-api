package com.jvlcode.spring_boot_demo.controllers;

import com.jvlcode.spring_boot_demo.entity.OfUsersEntity;
import com.jvlcode.spring_boot_demo.entity.UserEntity;
import com.jvlcode.spring_boot_demo.repository.OfUserRepository;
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
    public List<OfUsersEntity> getAllOfUsers() {
       return ofUserRepository.findAll();
    }

    @PostMapping
    public OfUsersEntity saveOfUser(@RequestBody OfUsersEntity ofUsersEntity) {
        ofUsersEntity.setPassword(passwordEncoder.encode(ofUsersEntity.getPassword()));
        return ofUserRepository.save(ofUsersEntity);
    }

    @GetMapping("/{id}")
    public OfUsersEntity getUserById(@PathVariable Long id) {
        return ofUserRepository.findById(id).orElseThrow();
    }
}
