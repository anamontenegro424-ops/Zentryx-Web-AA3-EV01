package com.zentryx;

import jakarta.persistence.*;

// Representa la tabla usuario de la base de datos Zentryx.
@Entity
@Table(name = "usuario")
public class Usuario {

    // Identificador único generado automáticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    // Datos personales y credenciales del usuario.
    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String apellido;

    @Column(nullable = false, unique = true, length = 50)
    private String documento;

    @Column(nullable = false, unique = true, length = 100)
    private String correo;

    // Almacenará la contraseña protegida mediante BCrypt.
    @Column(nullable = false, length = 255)
    private String contrasena;

    // Identificador del rol asignado al usuario.
    @Column(name = "id_rol", nullable = false)
    private Integer idRol;

    // Métodos para consultar y modificar los atributos.
    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }
}