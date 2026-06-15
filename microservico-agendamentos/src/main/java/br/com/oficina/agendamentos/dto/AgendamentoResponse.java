package br.com.oficina.agendamentos.dto;

import br.com.oficina.agendamentos.model.Agendamento;
import br.com.oficina.agendamentos.model.StatusAgendamento;

import java.time.LocalDateTime;

public class AgendamentoResponse {

    private Long id;
    private Long clienteId;
    private String descricaoServico;
    private LocalDateTime dataHora;
    private StatusAgendamento status;

    public AgendamentoResponse() {
    }

    public AgendamentoResponse(Long id, Long clienteId, String descricaoServico, LocalDateTime dataHora, StatusAgendamento status) {
        this.id = id;
        this.clienteId = clienteId;
        this.descricaoServico = descricaoServico;
        this.dataHora = dataHora;
        this.status = status;
    }

    public static AgendamentoResponse from(Agendamento agendamento) {
        return new AgendamentoResponse(
                agendamento.getId(),
                agendamento.getClienteId(),
                agendamento.getDescricaoServico(),
                agendamento.getDataHora(),
                agendamento.getStatus()
        );
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public String getDescricaoServico() {
        return descricaoServico;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public StatusAgendamento getStatus() {
        return status;
    }
}
