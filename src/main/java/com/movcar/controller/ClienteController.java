package com.movcar.controller;

import com.movcar.dto.ClienteDTO;
import com.movcar.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteService clienteService;

    @GetMapping("/{telefone}")
    public ResponseEntity<ClienteDTO> getByTelefone(@PathVariable String telefone) {
        ClienteDTO cliente = clienteService.getByTelefone(telefone);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> create(@RequestBody ClienteDTO dto) {
        ClienteDTO cliente = clienteService.createOrUpdate(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }
}
