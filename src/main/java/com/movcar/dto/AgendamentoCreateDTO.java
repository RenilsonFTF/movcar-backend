package com.movcar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgendamentoCreateDTO {
    private String telefone;
    private List<ItemAgendamentoDTO> itens;
    private String observacao;
}
