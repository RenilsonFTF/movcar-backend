package com.movcar.service;

import com.movcar.dto.AgendamentoCreateDTO;
import com.movcar.dto.AgendamentoResponseDTO;
import com.movcar.dto.AgendamentoResponseDTO.ItemDetalhado;
import com.movcar.dto.ClienteDTO;
import com.movcar.dto.ItemAgendamentoDTO;
import com.movcar.entity.Agendamento;
import com.movcar.entity.Cliente;
import com.movcar.entity.ItemAgendamento;
import com.movcar.entity.Servico;
import com.movcar.repository.AgendamentoRepository;
import com.movcar.repository.ClienteRepository;
import com.movcar.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {
    private final AgendamentoRepository agendamentoRepository;
    private final ClienteRepository clienteRepository;
    private final ServicoRepository servicoRepository;
    private final ClienteService clienteService;

    @Transactional
    public AgendamentoResponseDTO create(AgendamentoCreateDTO dto) {
        Cliente cliente = clienteRepository.findByTelefone(dto.getTelefone())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setDataAgendamento(LocalDateTime.now());
        agendamento.setObservacao(dto.getObservacao());

        BigDecimal total = BigDecimal.ZERO;
        boolean temServicoSobConsulta = false;
        List<ItemDetalhado> itensDetalhados = new ArrayList<>();

        for (ItemAgendamentoDTO itemDTO : dto.getItens()) {
            Servico servico = servicoRepository.findById(itemDTO.getIdServico())
                    .orElseThrow(() -> new RuntimeException("Serviço não encontrado: " + itemDTO.getIdServico()));

            ItemAgendamento item = new ItemAgendamento();
            item.setAgendamento(agendamento);
            item.setServico(servico);
            item.setQuantidade(itemDTO.getQuantidade());
            item.setPrecoPraticado(servico.getPreco() != null ? servico.getPreco() : BigDecimal.ZERO);

            agendamento.getItens().add(item);

            ItemDetalhado detalhe = new ItemDetalhado();
            detalhe.setNome(servico.getNome());
            detalhe.setVariante(servico.getVariante());
            detalhe.setPreco(servico.getPreco());
            detalhe.setQuantidade(itemDTO.getQuantidade());
            itensDetalhados.add(detalhe);

            if (servico.getPreco() != null) {
                BigDecimal subtotal = servico.getPreco()
                        .multiply(BigDecimal.valueOf(itemDTO.getQuantidade()));
                total = total.add(subtotal);
            } else {
                temServicoSobConsulta = true;
            }
        }

        total = total.setScale(2, RoundingMode.HALF_UP);
        agendamento.setValorTotal(total);
        agendamento.setSobConsulta(temServicoSobConsulta);

        agendamento = agendamentoRepository.save(agendamento);

        ClienteDTO clienteDTO = clienteService.getByTelefone(cliente.getTelefone());

        return AgendamentoResponseDTO.builder()
                .id(agendamento.getId())
                .cliente(clienteDTO)
                .itensDetalhados(itensDetalhados)
                .valorTotal(agendamento.getValorTotal())
                .criadoEm(agendamento.getCriadoEm())
                .sobConsulta(agendamento.isSobConsulta())
                .build();
    }

    public List<Agendamento> listByCliente(String telefone) {
        Cliente cliente = clienteRepository.findByTelefone(telefone)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return agendamentoRepository.findByCliente(cliente);
    }
}
