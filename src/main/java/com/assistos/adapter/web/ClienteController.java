package com.assistos.adapter.web;

import com.assistos.domain.Cliente;
import com.assistos.application.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clientes;

    public ClienteController(ClienteService clientes) {
        this.clientes = clientes;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('CONSULTA_CLIENTES')")
    public ResponseEntity<ResumoCliente> consultar(@PathVariable String id) {
        Cliente cliente = clientes.buscarPorId(id);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new ResumoCliente(cliente.id(), cliente.nome()));
    }

    public record ResumoCliente(String id, String nome) {}
}
