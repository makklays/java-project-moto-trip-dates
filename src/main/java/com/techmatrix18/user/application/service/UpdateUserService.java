package com.techmatrix18.user.application.service;

import com.techmatrix18.user.application.command.UpdateUserCommand;
import com.techmatrix18.user.application.port.in.UpdateUserUseCase;
import com.techmatrix18.user.application.port.out.UserRepository;
import com.techmatrix18.user.domain.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * UpdateUserService
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

@Service
public class UpdateUserService implements UpdateUserUseCase {

    private final UserRepository userRepository;

    public UpdateUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public User execute(UpdateUserCommand command) {
        User user = userRepository.findById(command.userId())
                .orElseThrow(() -> new RuntimeException("User not found: " + command.userId()));

        user.updateDatingProfile(
                command.username(),
                command.mobile(),
                command.nickname(),
                command.gender(),
                command.birthDate(),
                command.bio(),
                command.datingStatus()
        );

        return userRepository.save(user);
    }
}

