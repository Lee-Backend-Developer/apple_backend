package com.apple.applehomepage.user;

import com.apple.applehomepage.user.domain.User;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class UserTest {

    @Autowired
    private Validator validator;

    @Test
    void 사용자를_생성할_수_있다() {
        // given
        String lastName = "lee";
        String firstName = "daeseung";
        String email = "lee@gmail.com";
        String password = "1234";

        // when
        User user = User.builder()
                .lastName(lastName)
                .firstName(firstName)
                .email(email)
                .password(password)
                .build();
        //then
        assertThat(user.getLastName()).isEqualTo(lastName);
        assertThat(user.getFirstName()).isEqualTo(firstName);
        assertThat(user.getEmail()).isEqualTo(email);
        assertThat(user.getPassword()).isEqualTo(password);
    }


    @Test
    void 비밀번호가_8자_미만이면_예외가_발생한다() {
        // given
        String lastName = "lee";
        String firstName = "daeseung";
        String email = "lee@gmail.com";
        String password = "1234";

        // when
        User user = User.builder()
                .lastName(lastName)
                .firstName(firstName)
                .email(email)
                .password(password)
                .build();
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        // then
        assertThat(violations.size()).isEqualTo(1);
        List<String> messages = violations.stream().map(ConstraintViolation::getMessage).toList();
        assertThat(messages).contains("비밀번호는 최소 8자 이상이어야 합니다");
    }

    @Test
    void 이메일_아닐경우_예외가_발생한다() {
        // given
        String lastName = "lee";
        String firstName = "daeseung";
        String email = "asdfjakls";
        String password = "12341234";

        // when
        User user = User.builder()
                .lastName(lastName)
                .firstName(firstName)
                .email(email)
                .password(password)
                .build();
        Set<ConstraintViolation<User>> violations = validator.validate(user);

        // then
        assertThat(violations.size()).isEqualTo(1);
        List<String> messages = violations.stream().map(ConstraintViolation::getMessage).toList();
        messages.forEach(System.out::println);
        assertThat(messages).contains("올바른 이메일 형식이 아닙니다");
    }

}