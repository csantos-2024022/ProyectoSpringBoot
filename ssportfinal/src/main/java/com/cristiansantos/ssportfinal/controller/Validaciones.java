package com.cristiansantos.ssportfinal.controller;

import com.cristiansantos.ssportfinal.model.User;

public class Validaciones {

    public static boolean esEmailValido(User user) {
        String email = user.getEmail();
        return email != null && (email.endsWith("@gmail.com") || email.endsWith("@outlook.com") || email.endsWith("@kinal.com") || email.endsWith("@yahoo.com"));
    }
}