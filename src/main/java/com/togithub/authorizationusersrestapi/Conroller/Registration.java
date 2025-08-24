package com.togithub.authorizationusersrestapi.Conroller;

import com.togithub.authorizationusersrestapi.DTO.DefaultUserDTO;
import com.togithub.authorizationusersrestapi.DTO.RegisterUserDTO;
import com.togithub.authorizationusersrestapi.Service.RegisterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class Registration {
    private final RegisterService registerService;

    @PostMapping("/register")
    public DefaultUserDTO registerUser(@RequestBody @Valid RegisterUserDTO registerUserDTO) {
        return registerService.registerUser(registerUserDTO);
    }
}
