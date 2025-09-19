package com.elkabani.userregistration;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public UserService(UserRepository userRepository,
                       NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }
    public void registerUser(User user) {
        final String email = user.getEmail();

        if (hasEmail(email)) {
            throw new DuplicateRegistrationException(
                    "User with email '" + email + "' is already registered");
        }

        userRepository.save(user);
        notificationService.send("Welcome " + user.getName() +
                "! Registration successful for " + email, email);
    }

    private boolean hasEmail(String email) {
            try {
                User maybe = userRepository.findByEmail(email);
                return maybe != null;
            } catch (NoSuchMethodError | RuntimeException ignored2) {
                try {
                    User u = userRepository.findByEmail(email);
                    return u != null;
                } catch (NoSuchMethodError ignored3) {
                    throw new IllegalStateException(
                            "UserRepository needs existsByEmail(...) or findByEmail(...).");
                }

        }
    }
}
