package com.togithub.authorizationusersrestapi.Mapper;

import com.togithub.authorizationusersrestapi.DTO.DefaultUserDTO;
import com.togithub.authorizationusersrestapi.DTO.LoginUserDTO;
import com.togithub.authorizationusersrestapi.DTO.RegisterUserDTO;
import com.togithub.authorizationusersrestapi.Entity.User;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface DefaultUserMapper  {


    DefaultUserDTO mapFromUserToDefaultUserDTO(User from);

    User mapFromDefaultUserDTOToUser(DefaultUserDTO from);

    User mapFromRegisterUserDTOToUser(RegisterUserDTO from);

    User mapFromLoginUserDTOToUser(LoginUserDTO from);

}
