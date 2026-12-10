package com.sioms.controller;

public class Controller{
    private final AuthController authController;

    public Controller(AuthController authController){
        this.authController = authController;
    }

    public AuthController getAuthController() {
        return authController;
    }
}