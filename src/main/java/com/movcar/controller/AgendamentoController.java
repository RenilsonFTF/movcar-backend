package com.movcar.controller;

import com.movcar.dto.AgendamentoCreateDTO;
import com.movcar.dto.AgendamentoResponseDTO;
import com.movcar.entity.Agendamento;
import com.movcar.service.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {
    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> create(@RequestBody AgendamentoCreateDTO dto) {
        AgendamentoResponseDTO agendamento = agendamentoService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(agendamento);
    }

    @GetMapping
    public ResponseEntity<List<Agendamento>> listByCliente(@RequestParam String telefone) {
        List<Agendamento> agendamentos = agendamentoService.listByCliente(telefone);
        return ResponseEntity.ok(agendamentos);
    }
}
