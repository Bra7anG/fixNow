package com.FixNow.FixNow.repository;

import com.FixNow.FixNow.model.Incidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
//indicamos que es el repository
@Repository
//extendemos indicandole el model y el tipo de dato de nuestro id
public interface IncidenciaRepository extends JpaRepository<Incidencia, Integer> {
    //inicializamos el metodo para buscar por el estado atraves de una lista
    List<Incidencia> findByEstado(boolean estado);
}
