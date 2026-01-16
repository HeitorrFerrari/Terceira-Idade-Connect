package com.tIdadeConect.T_IdadeConect.Controler;

import com.tIdadeConect.T_IdadeConect.Entities.Aulas;
import com.tIdadeConect.T_IdadeConect.Services.AulasServices;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.tIdadeConect.T_IdadeConect.dto.AulaCreateDTO;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/aulas")

public class AulasControler {

    @Autowired
    private AulasServices aulasServices;

    @PostMapping
    public ResponseEntity<?> criarAula(@Valid @RequestBody AulaCreateDTO aulaDTO) {
        try {
            Aulas novaAula = aulasServices.criarAula(aulaDTO);
            return ResponseEntity.ok(novaAula);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Erro " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Aulas>> listarAulas () {
        return ResponseEntity.ok(aulasServices.listarAulas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aulas> buscarAulaPorId (@PathVariable Long id) {
        return aulasServices.listarAulaId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aulas> atualizarAula (
            @PathVariable Long id,
            @RequestBody Aulas aulaAtualizada
    ) {
        Aulas aulas = aulasServices.atualizarAulas(id, aulaAtualizada);
        return ResponseEntity.ok(aulas);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAula (@PathVariable Long id) {
        aulasServices.deletarAula(id);
        return ResponseEntity.noContent().build();
    }

}
