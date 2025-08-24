package com.togithub.authorizationusersrestapi.Exceptions;

public class FatalFoundUserByUserName extends RuntimeException {
    public FatalFoundUserByUserName(String message) {
        super(message);
    }
}
