package com.apple.applehomepage.user.service;

import com.apple.applehomepage.ErrorMessage;
import com.apple.applehomepage.user.domain.User;
import com.apple.applehomepage.user.repository.UserRepository;
import com.apple.applehomepage.user.request.SignUpRequest;
import com.apple.applehomepage.user.response.UserResponse;
import jakarta.persistence.EntityExistsException;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Transactional(readOnly = true)
@Service
public class UserService {

    private UserRepository userRepository;

    @Transactional
    public UserResponse signUp(SignUpRequest request) {
        if(userRepository.existsByEmail(request.email())) {
            throw new EntityExistsException(ErrorMessage.EntityExistsExceptionMessage);
        }
        User user = User.builder()
                .lastName(request.lastName())
                .firstName(request.firstName())
                .email(request.email())
                .password(request.password())
                .build();

        userRepository.save(user);

        return UserResponse.builder()
                .lastName(user.getLastName())
                .firstName(user.getFirstName())
                .email(user.getEmail())
                .build();
    }
}
