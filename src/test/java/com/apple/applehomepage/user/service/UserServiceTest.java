package com.apple.applehomepage.user.service;

import com.apple.applehomepage.user.domain.User;
import com.apple.applehomepage.user.repository.UserRepository;
import com.apple.applehomepage.user.request.SignUpRequest;
import com.apple.applehomepage.user.response.UserResponse;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void 회원가입_되어야한다() {
        // given
        String lastName = "daeseung";
        String firstName = "lee";
        String email = "lee@gmail.com";
        String password = "1234";

        SignUpRequest request = SignUpRequest.builder()
                .lastName(lastName)
                .firstName(firstName)
                .email(email)
                .password(password)
                .build();

        User user = User.builder()
                .lastName(lastName)
                .firstName(firstName)
                .email(email)
                .password(password)
                .build();

        Mockito.when(userRepository.save(Mockito.any(User.class)))
                .thenReturn(user);


        // when
        UserResponse response = userService.signUp(request);

        // then
        Assertions.assertThat(response.firstName()).isEqualTo(firstName);
    }

}