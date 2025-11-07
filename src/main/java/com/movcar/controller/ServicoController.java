package com.movcar.controller;

import com.movcar.dto.ServicoDTO;
import com.movcar.entity.Servico.TipoServico;
import com.movcar.service.ServicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
@RequiredArgsConstructor
public class ServicoController {
    private final ServicoService servicoService;

    @GetMapping
    public ResponseEntity<List<ServicoDTO>> listAll() {
        return ResponseEntity.ok(servicoService.listAll());
    }

    @GetMapping("/{tipo}")
    public ResponseEntity<List<ServicoDTO>> listByTipo(@PathVariable TipoServico tipo) {
        return ResponseEntity.ok(servicoService.listByTipo(tipo));
    }
}
