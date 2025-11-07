package com.movcar.dto;

import com.movcar.entity.Servico.TipoServico;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicoDTO {
    private Long id;
    private TipoServico tipo;
    private String nome;
    private String variante;
    private BigDecimal preco;
    private boolean ativo;
}
