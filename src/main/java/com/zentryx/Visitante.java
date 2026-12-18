package com.zentryx;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
@Entity
// Clase que representa la información de los visitantes de Zentryx.
public class Visitante {
// Identificador único del visitante generado automáticamente.
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_visitante")
private Long id;
// Datos personales y de identificación del visitante.
    private String nombre;
    private String documento;
    @Column(name = "tipo_documento")
private String tipoDocumento;
    // Placa del vehículo asociado al visitante.
    private String placa;
// Constructor vacío requerido por JPA.
    public Visitante() {
    }
// Constructor para inicializar los datos del visitante.
   public Visitante(String nombre, String documento,
                 String tipoDocumento, String placa) {
    this.nombre = nombre;
    this.documento = documento;
    this.tipoDocumento = tipoDocumento;
    this.placa = placa;
    }
// Métodos para consultar y modificar los datos del visitante.
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }
public String getTipoDocumento() {
    return tipoDocumento;
}

public void setTipoDocumento(String tipoDocumento) {
    this.tipoDocumento = tipoDocumento;
}
    public String getPlaca() {
        return placa;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
}