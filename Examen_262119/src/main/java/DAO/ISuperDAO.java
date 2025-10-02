/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import entity.SuperHeroJPA;
import java.util.List;

/**
 *
 * @author Josel
 */
public interface ISuperDAO {

    void insertar(SuperHeroJPA super1);

    void actualizar(SuperHeroJPA super1);

    void eliminar(long id);

    SuperHeroJPA buscar(long id);

    List<SuperHeroJPA> listar();
}
