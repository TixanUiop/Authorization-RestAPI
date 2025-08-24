package com.togithub.authorizationusersrestapi.DTO;

import com.togithub.authorizationusersrestapi.Entity.Role;
import lombok.Builder;

@Builder
public record DefaultUserDTO(Long id, String username, Role role) {
}
