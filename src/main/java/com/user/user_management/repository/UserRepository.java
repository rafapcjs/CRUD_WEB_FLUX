package com.user.user_management.repository;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import com.user.user_management.entity.User;

import reactor.core.publisher.Mono;

public interface UserRepository  extends R2dbcRepository <User, Long>{


    // spring boot genera la query reactiva automaticamente

    Mono<User> findByEmail(String email);
    
Mono <Boolean> existsByEmail(String email);
}
