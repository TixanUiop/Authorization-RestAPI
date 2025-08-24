package com.togithub.authorizationusersrestapi.Service;

import com.togithub.authorizationusersrestapi.DTO.LoginUserDTO;
import com.togithub.authorizationusersrestapi.Entity.Role;
import com.togithub.authorizationusersrestapi.Entity.User;
import com.togithub.authorizationusersrestapi.Exceptions.FatalAuthorizationRole;
import com.togithub.authorizationusersrestapi.Exceptions.FatalFoundUserByUserName;
import com.togithub.authorizationusersrestapi.Exceptions.FatalLoginUser;
import com.togithub.authorizationusersrestapi.Repository.UserRepository;
import com.togithub.authorizationusersrestapi.Security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public String login(LoginUserDTO dto) {
        User user = userRepository.findByUsername(dto.username())
                .orElseThrow(() -> new FatalFoundUserByUserName("User not found"));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new FatalLoginUser("Invalid credentials");
        }

        if (!user.getRole().equals(Role.USER)) {
            throw new FatalAuthorizationRole("User does not have the required role");
        }

        return jwtProvider.generateToken(user);
    }
}
