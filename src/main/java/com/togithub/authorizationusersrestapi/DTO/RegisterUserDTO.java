package com.togithub.authorizationusersrestapi.DTO;

import com.togithub.authorizationusersrestapi.Entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record RegisterUserDTO(@NotBlank String username, @Size(min = 4) @NotBlank String password, Role role) {
}
