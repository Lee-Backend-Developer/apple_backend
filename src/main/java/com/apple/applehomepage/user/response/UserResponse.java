package com.apple.applehomepage.user.response;

import lombok.Builder;

@Builder
public record UserResponse(
        String lastName,
        String firstName,
        String email
) {
}
