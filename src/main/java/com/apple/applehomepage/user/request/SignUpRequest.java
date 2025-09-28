package com.apple.applehomepage.user.request;

import lombok.Builder;

@Builder
public record SignUpRequest(
        String lastName,
        String firstName,
        String email,
        String password
) {

}
