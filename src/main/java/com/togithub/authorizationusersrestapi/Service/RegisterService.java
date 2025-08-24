package com.togithub.authorizationusersrestapi.Service;

import com.togithub.authorizationusersrestapi.DTO.DefaultUserDTO;
import com.togithub.authorizationusersrestapi.DTO.RegisterUserDTO;
import com.togithub.authorizationusersrestapi.Entity.User;
import com.togithub.authorizationusersrestapi.Mapper.DefaultUserMapper;
import com.togithub.authorizationusersrestapi.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final UserRepository userRepository;
    private final DefaultUserMapper defaultUserMapper;

    private final PasswordEncoder passwordEncoder;

    public DefaultUserDTO registerUser(RegisterUserDTO registerUserDTO) {
        User user = defaultUserMapper.mapFromRegisterUserDTOToUser(registerUserDTO);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User save = userRepository.save(user);

        return defaultUserMapper.mapFromUserToDefaultUserDTO(save);
    }

}
