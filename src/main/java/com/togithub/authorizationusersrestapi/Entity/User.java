package com.togithub.authorizationusersrestapi.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Table(name = "app_user")
public class User extends BaseEntity {
    private Long id;
    private String username;
    private String password;
    private Role role = Role.USER;
}
