package com.aluracursos.screenmatch.repository;

import com.aluracursos.screenmatch.model.Serie;
import org.springframework.data.jpa.repository.JpaRepository;
//No es posible instanciar un repository como lo hacemos con las clases
//asi que vamos a usar algo del diario de un desarrollador que se llama "Inyeccion de dependencias"
public interface SerieRepository extends JpaRepository<Serie, Long> {

}
