package com.abdallah.wallet.services;

import com.abdallah.wallet.dtos.UserRegistrationRequest;
import com.abdallah.wallet.entities.User;
import com.abdallah.wallet.exceptions.UserAlreadyExistsException;
import com.abdallah.wallet.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final WalletService walletService;

    @Autowired
    public UserService(UserRepository userRepository, WalletService walletService) {
        this.userRepository = userRepository;
        this.walletService = walletService;
    }

    @Transactional
    public User createUser(UserRegistrationRequest request) {

        validateUserAvailability(request.username(), request.email());

        User user = new User();
        user.setUserName(request.username());
        user.setEmail(request.email());

        User savedUser = userRepository.save(user);

        walletService.createDefaultWallet(savedUser);

        return savedUser;
    }

    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User with ID " + id + " not found"));
    }

    private void validateUserAvailability(String username, String email) {
        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("Email is already registered: " + email);
        }
        if (userRepository.existsByUserName(username)) {
            throw new UserAlreadyExistsException("Username is already taken: " + username);
        }
    }
}