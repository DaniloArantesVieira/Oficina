package br.com.oficina.agendamentos.client;

import br.com.oficina.agendamentos.dto.ClienteResponse;
import br.com.oficina.agendamentos.exception.RegraNegocioException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class ClienteClient {

    private final RestTemplate restTemplate;
    private final String clientesServiceUrl;

    public ClienteClient(RestTemplate restTemplate, @Value("${clientes.service.url}") String clientesServiceUrl) {
        this.restTemplate = restTemplate;
        this.clientesServiceUrl = clientesServiceUrl;
    }

    public void validarClienteExiste(Long clienteId) {
        try {
            ResponseEntity<ClienteResponse> response = restTemplate.getForEntity(
                    clientesServiceUrl + "/clientes/{id}",
                    ClienteResponse.class,
                    clienteId
            );

            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RegraNegocioException("Cliente nao encontrado no microservico de clientes");
            }
        } catch (HttpClientErrorException.NotFound exception) {
            throw new RegraNegocioException("Cliente nao encontrado no microservico de clientes");
        } catch (RestClientException exception) {
            throw new RegraNegocioException("Nao foi possivel consultar microservico de clientes");
        }
    }
}
