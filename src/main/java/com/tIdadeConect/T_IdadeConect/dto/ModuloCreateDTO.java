package com.tIdadeConect.T_IdadeConect.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;


@Data
public class ModuloCreateDTO {

    @NotNull(message = "O ID do curso é obrigatório")
    private Long cursoId;

    @NotNull(message = "O título é obrigatório")
    private String titulo;

    private int ordem;
}
