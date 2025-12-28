package com.worch.service;

import com.worch.exceptions.UserNotAuthenticatedException;
import com.worch.exceptions.UserNotFoundException;
import com.worch.model.entity.User;
import com.worch.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getUserById(String id) {
        return userRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new UserNotFoundException("Нет пользователя с таким id: " + id));
    }

    public UUID getCurrentUserId() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getName())) {
            throw new UserNotAuthenticatedException("User is not authenticated");
        }

        String phone = auth.getName(); // тут должен быть phone (например +316...)
        return userRepository.findByPhone(phone)
                .orElseThrow(() -> new UserNotFoundException("Текущий пользователь не найден: " + phone))
                .getId();
    }

}
