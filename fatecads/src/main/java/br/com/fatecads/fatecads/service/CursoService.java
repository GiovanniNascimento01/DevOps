package br.com.fatecads.fatecads.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import br.com.fatecads.fatecads.entity.Curso;
import br.com.fatecads.fatecads.repository.CursoRepository;

public class CursoService {
    
   @Autowired
   private CursoRepository cursoRepository;
   
   public Curso save(Curso curso){
        return cursoRepository.save(curso);
    }

    // Método para listar todos os alunos
    public List<Curso> findAll(){
        return cursoRepository.findAll();
    }

    public void deleteById(Integer id){
        cursoRepository.deleteById(id);
    }

    public Curso findById(Integer id){
        return cursoRepository.findById(id).orElse(null);
    }
}
