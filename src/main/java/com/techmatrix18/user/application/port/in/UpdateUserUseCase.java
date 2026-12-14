package com.techmatrix18.user.application.port.in;

import com.techmatrix18.user.application.command.UpdateUserCommand;
import com.techmatrix18.user.domain.model.User;

/**
 * UpdateUserUseCase
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

public interface UpdateUserUseCase {
    User execute(UpdateUserCommand command);
}

