package com.togithub.authorizationusersrestapi.Exceptions;

public class FatalAuthorizationRole extends RuntimeException {
    public FatalAuthorizationRole(String message) {
        super(message);
    }
}
