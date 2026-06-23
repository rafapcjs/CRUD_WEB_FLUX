package com.user.user_management.service.impl;

import org.springframework.stereotype.Service;

import com.user.user_management.entity.User;
import com.user.user_management.repository.UserRepository;
import com.user.user_management.service.UserService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override

    public Flux<User> findAll() {

        return userRepository.findAll();
    }

    @Override
    public Mono<User> findById(Long id) {

        return userRepository.findById(id)
                .switchIfEmpty(

                        // si no existe _> error
                        Mono.error(new RuntimeException("User not found" + id)));
    }

    @Override
    public Mono<User> create(User user) {

        return userRepository.existsByEmail(user.getEmail())
                .flatMap(exists -> {

                    if (exists) {
                        return Mono.error(
                                new RuntimeException("Email ya registrado"));
                    }
                    user.setActive(true);
                    return userRepository.save(user);
                });
    }

    @Override
    public Mono<User> update(Long id, User updatedUser) {
 
 return findById(id).flatMap(
    exisiting-> {

        exisiting.setName(updatedUser.getName());
        exisiting.setEmail(updatedUser.getEmail());
        
        return userRepository.save(exisiting);
    }
 );
 


 
    }

    @Override
    public Mono<Void> delete(Long id) {

return findById(id)
.flatMap(userRepository::delete);
    }

}
