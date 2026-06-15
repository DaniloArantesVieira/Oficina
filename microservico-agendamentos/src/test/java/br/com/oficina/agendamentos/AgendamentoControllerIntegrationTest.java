package br.com.oficina.agendamentos;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.AutoConfigureMockRestServiceServer;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.client.ExpectedCount.once;
import static org.springframework.test.web.client.ExpectedCount.twice;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureMockRestServiceServer
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class AgendamentoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MockRestServiceServer mockServer;

    @Test
    void deveCriarListarBuscarAtualizarEExcluirAgendamentoQuandoClienteExiste() throws Exception {
        String dataCriacao = LocalDateTime.now().plusDays(1).withNano(0).toString();
        String dataAtualizacao = LocalDateTime.now().plusDays(2).withNano(0).toString();

        mockServer.expect(twice(), requestTo("http://localhost:8081/clientes/1"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess("{\"id\":1,\"nome\":\"Maria Silva\"}", MediaType.APPLICATION_JSON));

        String criado = mockMvc.perform(post("/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"descricaoServico\":\"Troca de oleo\",\"dataHora\":\"" + dataCriacao + "\",\"status\":\"PENDENTE\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.clienteId").value(1))
                .andExpect(jsonPath("$.descricaoServico").value("Troca de oleo"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        String id = criado.replaceAll(".*\"id\":(\\d+).*", "$1");

        mockMvc.perform(get("/agendamentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        mockMvc.perform(get("/agendamentos/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PENDENTE"));

        mockMvc.perform(put("/agendamentos/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"descricaoServico\":\"Alinhamento\",\"dataHora\":\"" + dataAtualizacao + "\",\"status\":\"CONFIRMADO\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.descricaoServico").value("Alinhamento"))
                .andExpect(jsonPath("$.status").value("CONFIRMADO"));

        mockMvc.perform(delete("/agendamentos/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/agendamentos/" + id))
                .andExpect(status().isNotFound());

        mockServer.verify();
    }

    @Test
    void deveRejeitarAgendamentoQuandoClienteNaoExiste() throws Exception {
        String data = LocalDateTime.now().plusDays(1).withNano(0).toString();

        mockServer.expect(once(), requestTo("http://localhost:8081/clientes/99"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        mockMvc.perform(post("/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":99,\"descricaoServico\":\"Troca de pneus\",\"dataHora\":\"" + data + "\",\"status\":\"PENDENTE\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").value("Cliente nao encontrado no microservico de clientes"));

        mockServer.verify();
    }

    @Test
    void deveRejeitarAgendamentoComDadosInvalidos() throws Exception {
        String dataPassada = LocalDateTime.now().minusDays(1).withNano(0).toString();

        mockMvc.perform(post("/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":null,\"descricaoServico\":\"\",\"dataHora\":\"" + dataPassada + "\",\"status\":\"PENDENTE\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erro").value("Dados invalidos"));
    }
}
