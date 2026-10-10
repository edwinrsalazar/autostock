package com.autostock.autostock.dto;

public class LoginResponse {

    private String mensaje;
    private String username;
    private String rol;

    public LoginResponse() {
    }

    public LoginResponse(String mensaje, String username, String rol) {
        this.mensaje = mensaje;
        this.username = username;
        this.rol = rol;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}