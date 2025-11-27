package com.fooddelivery.util;

import com.fooddelivery.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtils {

    private static UserRepository staticUserRepository;

    @Autowired
    public SecurityUtils(UserRepository userRepository) {
        SecurityUtils.staticUserRepository = userRepository;
    }

    public static Long getUserIdByEmail(String email) {
        return staticUserRepository.findByEmail(email)
                .map(u -> u.getId())
                .orElseThrow(() -> new RuntimeException("User not found: " + email));
    }
}


