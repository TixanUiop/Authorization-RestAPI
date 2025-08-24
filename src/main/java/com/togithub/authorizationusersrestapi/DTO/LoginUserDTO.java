package com.togithub.authorizationusersrestapi.DTO;

import com.togithub.authorizationusersrestapi.Entity.Role;
import lombok.Builder;

@Builder
public record LoginUserDTO(String username, String password, Role role) {
}
