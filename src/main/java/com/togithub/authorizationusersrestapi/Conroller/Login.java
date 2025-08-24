package com.togithub.authorizationusersrestapi.Conroller;


import com.togithub.authorizationusersrestapi.DTO.LoginUserDTO;
import com.togithub.authorizationusersrestapi.Service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
@RequiredArgsConstructor
public class Login {

    private final LoginService loginService;

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginUserDTO loginUserDTO) {
        return loginService.login(loginUserDTO);
    }


}
