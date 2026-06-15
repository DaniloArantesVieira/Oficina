package br.com.oficina.agendamentos.dto;

import br.com.oficina.agendamentos.model.StatusAgendamento;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class AgendamentoRequest {

    @NotNull(message = "Cliente e obrigatorio")
    private Long clienteId;

    @NotBlank(message = "Descricao do servico e obrigatoria")
    private String descricaoServico;

    @NotNull(message = "Data e hora sao obrigatorias")
    @Future(message = "Data e hora devem estar no futuro")
    private LocalDateTime dataHora;

    @NotNull(message = "Status e obrigatorio")
    private StatusAgendamento status;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getDescricaoServico() {
        return descricaoServico;
    }

    public void setDescricaoServico(String descricaoServico) {
        this.descricaoServico = descricaoServico;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public void setStatus(StatusAgendamento status) {
        this.status = status;
    }
}
