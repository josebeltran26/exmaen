/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.persistence.Embeddable;

/**
 *
 * @author Josel
 */
@Embeddable
public class Identidadmaestra {

    private String nombreReal;
    private String ciudad;
    private String ocupacion;
    

    public String getNombreReal() {
        return nombreReal;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setNombreReal(String nombreReal) {
        this.nombreReal = nombreReal;
    }

    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Identidadmaestra(String nombreReal, String ciudad, String ocupacion) {
        this.nombreReal = nombreReal;
        this.ciudad = ciudad;
        this.ocupacion = ocupacion;
    }

    public Identidadmaestra() {
    }

    

}
