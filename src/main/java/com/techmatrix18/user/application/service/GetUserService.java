package com.techmatrix18.user.application.service;

import com.techmatrix18.user.application.port.in.GetUserUseCase;
import com.techmatrix18.user.application.query.GetUserQuery;
import com.techmatrix18.user.application.port.out.UserRepository;
import com.techmatrix18.user.domain.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service orchestrator for retrieving a user profile by ID.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

@Service
public class GetUserService implements GetUserUseCase {

    private final UserRepository userRepository;

    public GetUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public User execute(GetUserQuery query) {
        return userRepository.findById(query.id())
                .orElseThrow(() -> new RuntimeException("User not found: " + query.id()));
    }
}

