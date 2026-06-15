package br.com.oficina.agendamentos.repository;

import br.com.oficina.agendamentos.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}
