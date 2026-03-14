package org.arpitco.authappbackend.dtos;

public record LoginRequest(
        String email,
        String password
) {
}
