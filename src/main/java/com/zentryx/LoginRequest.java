package com.zentryx;

// Recibe las credenciales necesarias para iniciar sesión.
public class LoginRequest {

    // Correo electrónico utilizado como usuario.
    private String correo;

    // Contraseña ingresada para validar la identidad.
    private String contrasena;

    // Obtiene el correo electrónico.
    public String getCorreo() {
        return correo;
    }

    // Asigna el correo electrónico.
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Obtiene la contraseña.
    public String getContrasena() {
        return contrasena;
    }

    // Asigna la contraseña.
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}