/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import java.io.Serializable;

/**
 *
 * @author Josel
 */
@Entity
public class SuperHeroJPA implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @Column(unique = true)
    private String nombre;
    @Enumerated(EnumType.STRING)
    private universo universo;
    @Embedded
    private Identidadmaestra identidadmaestra;
    @Transient
    private String fraseIcon;

    

    public SuperHeroJPA(String nombre, universo universo, Identidadmaestra identidadmaestra, String fraseIcon) {
        this.nombre = nombre;
        this.universo = universo;
        this.identidadmaestra = identidadmaestra;
        this.fraseIcon = fraseIcon;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public universo getUniverso() {
        return universo;
    }

    public Identidadmaestra getIdentidadmaestra() {
        return identidadmaestra;
    }

    public String getFraseIcon() {
        return fraseIcon;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setUniverso(universo universo) {
        this.universo = universo;
    }

    public void setIdentidadmaestra(Identidadmaestra identidadmaestra) {
        this.identidadmaestra = identidadmaestra;
    }

    public void setFraseIcon(String fraseIcon) {
        this.fraseIcon = fraseIcon;
    }
    

}
