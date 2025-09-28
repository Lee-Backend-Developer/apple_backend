package com.apple.applehomepage.user.service;

import com.apple.applehomepage.ErrorMessage;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void 새로운_사용자를_회원가입_되어야한다() {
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

        when(userRepository.save(any(User.class)))
                .thenReturn(user);


        // when
        UserResponse response = userService.signUp(request);

        // then
        Assertions.assertThat(response.firstName()).isEqualTo(firstName);
    }

    @Test
    void 이미_존재하는_이메일로_회원가입시_예외가_발생한다(){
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
        when(userRepository.existsByEmail(email)).thenReturn(true);

        // when & then
        Assertions.assertThatThrownBy(() -> userService.signUp(request))
                .hasMessage(ErrorMessage.EntityExistsExceptionMessage);
    }

}