package com.togithub.authorizationusersrestapi.DTO;

import com.togithub.authorizationusersrestapi.Entity.Role;
import lombok.Builder;
import lombok.Data;

@Builder
public record UserDTO(Long id, String username, String password, Role role) {
}
