package com.movcar.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgendamentoResponseDTO {
    private Long id;
    private ClienteDTO cliente;
    private List<ItemDetalhado> itensDetalhados;
    private BigDecimal valorTotal;
    private LocalDateTime criadoEm;
    private boolean sobConsulta;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemDetalhado {
        private String nome;
        private String variante;
        private BigDecimal preco;
        private Integer quantidade;
    }
}
