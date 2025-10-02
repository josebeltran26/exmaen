/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.examen_262119;

import DAO.ISuperDAO;
import DAO.SuperDAO;
import entity.Identidadmaestra;
import entity.SuperHeroJPA;
import entity.universo;

/**
 *
 * @author Josel
 */
public class Examen_262119 {

    public static void main(String[] args) {
        ISuperDAO dao = new SuperDAO();

        SuperHeroJPA spiderman = new SuperHeroJPA(
                "Spider-Man",
                universo.MARVEL,
                new Identidadmaestra("Peter Parker", "New York", "Fotógrafo"),
                "Con gran poder viene gran responsabilidad"
        );

        SuperHeroJPA batman = new SuperHeroJPA(
                "Batman",
                universo.DC,
                new Identidadmaestra("Bruce Wayne", "Gotham", "Empresario"),
                "Soy la venganza"
        );

        SuperHeroJPA goku = new SuperHeroJPA(
                "Goku",
                universo.INDEPENDIENTE,
                new Identidadmaestra("Kakarotto", "Planeta Tierra", "Guerrero"),
                "!Kamehameha!"
        );
        dao.insertar(goku);
        dao.insertar(spiderman);
        dao.insertar(batman);

        System.out.println("Lista inicial de superhéroes:");
        dao.listar().forEach(h -> System.out.println(h.getId() + " - " + h.getNombre() + " (" + h.getUniverso() + ")"));
        SuperHeroJPA batmanBD = dao.buscar(batman.getId());
        batmanBD.getIdentidadmaestra().setCiudad("Ciudad gotica");
        dao.actualizar(batman);

        System.out.println("Lista despues de modificar a batman");
        dao.listar().forEach(h -> System.out.println(h.getId() + "-" + h.getNombre() + "[" + h.getIdentidadmaestra().getCiudad() + "]"));
        dao.eliminar(spiderman.getId());
        System.out.println("lista despues de liminar a spiterman");
        dao.listar().forEach(h -> System.out.println(h.getId() + " - " + h.getNombre()));
    }

}
