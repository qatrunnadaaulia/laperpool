package com.laperpool.controller;

import jakarta.servlet.http.HttpSession;

public abstract class BaseController {

    protected boolean isLogin(HttpSession session) {
        return session.getAttribute("username") != null;
    }

    protected String redirectToMenu() {
        return "redirect:/menu";
    }
}