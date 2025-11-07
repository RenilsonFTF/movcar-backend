package com.movcar.repository;

import com.movcar.entity.Servico;
import com.movcar.entity.Servico.TipoServico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {
    List<Servico> findByTipoAndAtivoTrue(TipoServico tipo);
    List<Servico> findByAtivoTrue();
}
