package br.com.oficina.clientes.service;

import br.com.oficina.clientes.dto.ClienteRequest;
import br.com.oficina.clientes.exception.RecursoNaoEncontradoException;
import br.com.oficina.clientes.exception.RegraNegocioException;
import br.com.oficina.clientes.model.Cliente;
import br.com.oficina.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente nao encontrado"));
    }

    public Cliente criar(ClienteRequest request) {
        validarCpfDisponivel(request.getCpf());
        Cliente cliente = new Cliente(request.getNome(), request.getCpf(), request.getTelefone(), request.getEmail());
        return repository.save(cliente);
    }

    public Cliente atualizar(Long id, ClienteRequest request) {
        Cliente cliente = buscarPorId(id);
        validarCpfDisponivelParaAtualizacao(request.getCpf(), id);

        cliente.setNome(request.getNome());
        cliente.setCpf(request.getCpf());
        cliente.setTelefone(request.getTelefone());
        cliente.setEmail(request.getEmail());

        return repository.save(cliente);
    }

    public void excluir(Long id) {
        Cliente cliente = buscarPorId(id);
        repository.delete(cliente);
    }

    private void validarCpfDisponivel(String cpf) {
        if (repository.existsByCpf(cpf)) {
            throw new RegraNegocioException("CPF ja cadastrado");
        }
    }

    private void validarCpfDisponivelParaAtualizacao(String cpf, Long id) {
        if (repository.existsByCpfAndIdNot(cpf, id)) {
            throw new RegraNegocioException("CPF ja cadastrado");
        }
    }
}
