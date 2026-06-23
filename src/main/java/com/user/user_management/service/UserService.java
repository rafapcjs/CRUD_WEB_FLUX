package com.user.user_management.service;

import com.user.user_management.entity.User;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {
Flux <User> findAll();

Mono<User> findById(Long id);

Mono <User> create (User user);
Mono <User> update (Long id,User user );
Mono <Void> delete (Long id);
}
