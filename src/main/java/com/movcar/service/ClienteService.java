package com.movcar.service;

import com.movcar.dto.ClienteDTO;
import com.movcar.dto.EnderecoDTO;
import com.movcar.entity.Cliente;
import com.movcar.entity.Endereco;
import com.movcar.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteDTO getByTelefone(String telefone) {
        return clienteRepository.findByTelefone(telefone)
                .map(this::toDTO)
                .orElse(null);
    }

    @Transactional
    public ClienteDTO createOrUpdate(ClienteDTO dto) {
        Cliente cliente = clienteRepository.findByTelefone(dto.getTelefone())
                .orElse(new Cliente());

        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());

        if (dto.getEndereco() != null) {
            if (cliente.getEndereco() == null) {
                cliente.setEndereco(new Endereco());
            }
            Endereco endereco = cliente.getEndereco();
            EnderecoDTO endDTO = dto.getEndereco();
            endereco.setCep(endDTO.getCep());
            endereco.setLogradouro(endDTO.getLogradouro());
            endereco.setNumero(endDTO.getNumero());
            endereco.setComplemento(endDTO.getComplemento());
            endereco.setBairro(endDTO.getBairro());
            endereco.setCidade(endDTO.getCidade());
            endereco.setEstado(endDTO.getEstado());
        }

        cliente = clienteRepository.save(cliente);
        return toDTO(cliente);
    }

    private ClienteDTO toDTO(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNome(cliente.getNome());
        dto.setTelefone(cliente.getTelefone());

        if (cliente.getEndereco() != null) {
            EnderecoDTO enderecoDTO = new EnderecoDTO();
            enderecoDTO.setId(cliente.getEndereco().getId());
            enderecoDTO.setCep(cliente.getEndereco().getCep());
            enderecoDTO.setLogradouro(cliente.getEndereco().getLogradouro());
            enderecoDTO.setNumero(cliente.getEndereco().getNumero());
            enderecoDTO.setComplemento(cliente.getEndereco().getComplemento());
            enderecoDTO.setBairro(cliente.getEndereco().getBairro());
            enderecoDTO.setCidade(cliente.getEndereco().getCidade());
            enderecoDTO.setEstado(cliente.getEndereco().getEstado());
            dto.setEndereco(enderecoDTO);
        }

        return dto;
    }
}
