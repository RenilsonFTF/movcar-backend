package com.movcar.service;

import com.movcar.dto.ServicoDTO;
import com.movcar.entity.Servico;
import com.movcar.entity.Servico.TipoServico;
import com.movcar.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServicoService {
    private final ServicoRepository servicoRepository;

    public List<ServicoDTO> listAll() {
        return servicoRepository.findByAtivoTrue().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ServicoDTO> listByTipo(TipoServico tipo) {
        return servicoRepository.findByTipoAndAtivoTrue(tipo).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ServicoDTO toDTO(Servico servico) {
        return new ServicoDTO(
                servico.getId(),
                servico.getTipo(),
                servico.getNome(),
                servico.getVariante(),
                servico.getPreco(),
                servico.isAtivo()
        );
    }
}
