package br.com.oficina.agendamentos.service;

import br.com.oficina.agendamentos.client.ClienteClient;
import br.com.oficina.agendamentos.dto.AgendamentoRequest;
import br.com.oficina.agendamentos.exception.RecursoNaoEncontradoException;
import br.com.oficina.agendamentos.model.Agendamento;
import br.com.oficina.agendamentos.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;
    private final ClienteClient clienteClient;

    public AgendamentoService(AgendamentoRepository repository, ClienteClient clienteClient) {
        this.repository = repository;
        this.clienteClient = clienteClient;
    }

    public List<Agendamento> listar() {
        return repository.findAll();
    }

    public Agendamento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento nao encontrado"));
    }

    public Agendamento criar(AgendamentoRequest request) {
        clienteClient.validarClienteExiste(request.getClienteId());
        Agendamento agendamento = new Agendamento(
                request.getClienteId(),
                request.getDescricaoServico(),
                request.getDataHora(),
                request.getStatus()
        );
        return repository.save(agendamento);
    }

    public Agendamento atualizar(Long id, AgendamentoRequest request) {
        Agendamento agendamento = buscarPorId(id);
        clienteClient.validarClienteExiste(request.getClienteId());

        agendamento.setClienteId(request.getClienteId());
        agendamento.setDescricaoServico(request.getDescricaoServico());
        agendamento.setDataHora(request.getDataHora());
        agendamento.setStatus(request.getStatus());

        return repository.save(agendamento);
    }

    public void excluir(Long id) {
        Agendamento agendamento = buscarPorId(id);
        repository.delete(agendamento);
    }
}
