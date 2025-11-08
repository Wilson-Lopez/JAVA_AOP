package com.Lopez.Grud_Spring_Boot.services;

import com.Lopez.Grud_Spring_Boot.domain.entities.Curso;

import java.util.List;

public interface CursoService {
    public void grabar(Curso curso);
    public void eliminar(int id);
    public Curso buscar(Integer id);
    public List<Curso> listar();
}
