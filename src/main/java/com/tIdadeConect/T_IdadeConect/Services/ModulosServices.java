package com.tIdadeConect.T_IdadeConect.Services;

import com.tIdadeConect.T_IdadeConect.Entities.Cursos;
import com.tIdadeConect.T_IdadeConect.Entities.Modulos;
import com.tIdadeConect.T_IdadeConect.repositories.CursosRepository;
import com.tIdadeConect.T_IdadeConect.repositories.ModulosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.tIdadeConect.T_IdadeConect.dto.ModuloCreateDTO;

@Service
public class ModulosServices {

    @Autowired
    private ModulosRepository modulosRepository;

    @Autowired
    private CursosRepository cursosRepository;

    public Modulos criarModulo(ModuloCreateDTO moduloDTO) {
        Cursos curso = cursosRepository.findById(moduloDTO.getCursoId())
                .orElseThrow(() -> new RuntimeException("Curso com ID " + moduloDTO.getCursoId() + " não encontrado"));

        Modulos novoModulo = new Modulos();
        novoModulo.setTitulo(moduloDTO.getTitulo());
        novoModulo.setOrdem(moduloDTO.getOrdem());
        novoModulo.setCurso(curso); // 3. Associa o curso encontrado

        return modulosRepository.save(novoModulo);
    }

    public List<Modulos> listarModulos() {
        return modulosRepository.findAll();
    }

    public Optional<Modulos> listarModuloId(Long id) {
        return modulosRepository.findById(id);
    }

    public Modulos atualizarModulo(Long id, Modulos novoModulo) {
        Modulos moduloExistente = modulosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modulo não encontrado"));

        moduloExistente.setTitulo(novoModulo.getTitulo());
        moduloExistente.setOrdem(novoModulo.getOrdem());

        if (novoModulo.getCurso() != null && novoModulo.getCurso().getId() != null) {
            Cursos curso = cursosRepository.findById(novoModulo.getCurso().getId())
                    .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
            moduloExistente.setCurso(curso);
        }

        return modulosRepository.save(moduloExistente);
    }

    public void deletarModulo(Long id) {
        modulosRepository.deleteById(id);
    }
}