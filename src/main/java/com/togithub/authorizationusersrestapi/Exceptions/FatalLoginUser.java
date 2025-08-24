package com.togithub.authorizationusersrestapi.Exceptions;

public class FatalLoginUser extends RuntimeException {
    public FatalLoginUser(String message) {
        super(message);
    }
}
