package com.tIdadeConect.T_IdadeConect.Services;

import com.tIdadeConect.T_IdadeConect.Entities.Aulas;
import com.tIdadeConect.T_IdadeConect.Entities.Modulos;
import com.tIdadeConect.T_IdadeConect.dto.AulaCreateDTO;
import com.tIdadeConect.T_IdadeConect.repositories.AulasRepository;
import com.tIdadeConect.T_IdadeConect.repositories.ModulosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AulasServices {

    @Autowired
    private AulasRepository aulasRepository;

    @Autowired
    private ModulosRepository modulosRepository;

    public Aulas criarAula(AulaCreateDTO aulaDTO) {
        Modulos modulo = modulosRepository.findById(aulaDTO.getModuloId())
                .orElseThrow(() -> new RuntimeException("Módulo com ID " + aulaDTO.getModuloId() + " não encontrado"));

        Aulas novaAula = new Aulas();
        novaAula.setTitulo(aulaDTO.getTitulo());
        novaAula.setVideoUrl(aulaDTO.getVideoUrl());
        novaAula.setOrdem(aulaDTO.getOrdem());
        novaAula.setDuracaoSegundos(aulaDTO.getDuracaoSegundos());
        novaAula.setModulo(modulo);

        return aulasRepository.save(novaAula);
    }

    public List<Aulas> listarAulas() {
        return aulasRepository.findAll();
    }

    public Optional<Aulas> listarAulaId (Long id) {
        return aulasRepository.findById(id);
    }

    public Aulas atualizarAulas (Long id, Aulas novaAula) {

        Aulas aulaExistente = aulasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aula não encontrada"));

        aulaExistente.setTitulo(novaAula.getTitulo());
        aulaExistente.setModulo(novaAula.getModulo());
        aulaExistente.setVideoUrl(novaAula.getVideoUrl());
        aulaExistente.setOrdem(novaAula.getOrdem());

        return aulasRepository.save(aulaExistente);

    }

    public void deletarAula (Long id) {
        aulasRepository.deleteById(id);
    }

}
