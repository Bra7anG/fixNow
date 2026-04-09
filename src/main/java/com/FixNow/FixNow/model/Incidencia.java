package com.FixNow.FixNow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
//CREA LA TABLA
@Entity
public class Incidencia {
    //define el id
    @Id
    //creamos los atributos con las validaciones y despues contructores y getters y setters
    @NotNull(message = "error: el id no puede ser nulo")
    private Integer id;
    @NotBlank(message = "error: el titulo no puede estar vacio")
    private String titulo;
    @NotBlank(message = "error: la descripcion no puede estar vacia")
    private String descripcion;
    @NotNull(message = "error: el estado no puede estar vacio")
    private boolean estado;
    @NotBlank(message = "error: la prioridad no puede estar vacia")
    private String prioridad;
    @NotBlank(message = "error: el usuario no puede estar vacio")
    private String usuarioReportante;
    @NotNull(message = "error: la fecha no puede estar vacia")
    private Date fechaRegistro;

    public Incidencia() {
    }

    public Incidencia(Integer id, String titulo, String descripcion, boolean estado, String prioridad, String usuarioReportante, Date fechaRegistro) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.usuarioReportante = usuarioReportante;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getId() {

        return id;
    }

    public void setId(Integer id) {

        this.id = id;
    }

    public String getTitulo() {

        return titulo;
    }

    public void setTitulo(String titulo) {

        this.titulo = titulo;
    }

    public String getDescripcion() {

        return descripcion;
    }

    public void setDescripcion(String descripcion) {

        this.descripcion = descripcion;
    }

    public boolean isEstado() {

        return estado;
    }

    public void setEstado(boolean estado) {

        this.estado = estado;
    }

    public String getPrioridad() {

        return prioridad;
    }

    public void setPrioridad(String prioridad) {

        this.prioridad = prioridad;
    }

    public String getUsuarioReportante() {

        return usuarioReportante;
    }

    public void setUsuarioReportante(String usuarioReportante) {

        this.usuarioReportante = usuarioReportante;
    }

    public Date getFechaRegistro() {

        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {

        this.fechaRegistro = fechaRegistro;
    }
}
