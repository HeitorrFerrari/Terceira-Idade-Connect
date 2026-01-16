package com.tIdadeConect.T_IdadeConect.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AulaCreateDTO {

    @NotNull(message = "O ID do módulo é obrigatório")
    private Long moduloId;

    @NotNull(message = "O titulo é obrigatório")
    private String titulo;

    @NotNull(message = "A URL do vídeo é obrigatória")
    private String videoUrl;

    private int ordem;

    private Integer duracaoSegundos;
}
