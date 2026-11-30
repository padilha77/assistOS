package com.assistos;

import com.assistos.domain.Cliente;
import com.assistos.application.ClienteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.main.web-application-type=servlet")
@AutoConfigureMockMvc
class ClienteApiTest {
    @Autowired ClienteService clientes;
    @Autowired MockMvc http;

    @Test
    void exigeAutenticacao() throws Exception {
        http.perform(get("/clientes/123").accept("application/json")).andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "atendente", roles = "CONSULTA_CLIENTES")
    void consultaCadastroAtualizadoEExcluido() throws Exception {
        Cliente inicial = clientes.cadastrar("Ana", "12345678901", "11900000001", "ana@example.com", "123456789");
        assertThrows(IllegalArgumentException.class, () -> clientes.cadastrar("Outra", "12345678902",
                "11900000002", "ANA@example.com", "123456788"));
        assertTrue(clientes.atualizar(new Cliente("Ana Lima", inicial.cpf(), inicial.telefone(),
                inicial.email(), inicial.rg(), inicial.id())));
        http.perform(get("/clientes/{id}", inicial.id()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana Lima"))
                .andExpect(jsonPath("$.id").value(inicial.id()))
                .andExpect(jsonPath("$.*", org.hamcrest.Matchers.hasSize(2)));
        http.perform(get("/clientes/{id}", inicial.id())
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("visitante")))
                .andExpect(status().isForbidden());
        clientes.excluir(inicial.id());
        http.perform(get("/clientes/{id}", inicial.id())).andExpect(status().isNotFound());
    }
}
