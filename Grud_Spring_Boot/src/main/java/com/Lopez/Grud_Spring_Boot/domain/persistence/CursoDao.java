package com.Lopez.Grud_Spring_Boot.domain.persistence;

import com.Lopez.Grud_Spring_Boot.domain.entities.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoDao extends CrudRepository<Curso,Integer> {
}
