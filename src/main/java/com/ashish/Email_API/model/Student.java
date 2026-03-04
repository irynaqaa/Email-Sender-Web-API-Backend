package com.ashish.Email_API.model;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "estudiante")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_estudiante;
    private String nombre1;
    private BigDecimal promedio;

    public Integer getIdEstudiante() {
        return id_estudiante;
    }

    public void setIdEstudiante(Integer id_estudiante) {
        this.id_estudiante = id_estudiante;
    }

    public String getNombre1() {
        return nombre1;
    }

    public void setNombre1(String nombre1) {
        this.nombre1 = nombre1;
    }

    public BigDecimal getPromedio() {
        return promedio;
    }

    public void setPromedio(BigDecimal promedio) {
        this.promedio = promedio;
    }
}