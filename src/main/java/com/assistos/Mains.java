package com.assistos;

import com.assistos.repository.ClienteRepository;
import com.assistos.repository.OrdemServicoRepository;
import com.assistos.service.ClienteService;
import com.assistos.service.OrdemServicoService;
import com.assistos.service.port.Clientes;
import com.assistos.service.port.Ordens;
import com.assistos.view.ClienteMenu;
import com.assistos.view.OrdemServicoMenu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Mains {
    public static void main(String[] args) {
        try (var contexto = SpringApplication.run(Mains.class, args)) {
            contexto.getBean(ClienteMenu.class).menuCliente();
        }
    }

    @Bean
    Clientes clientes() {
        return new ClienteRepository();
    }

    @Bean
    Ordens ordens() {
        return new OrdemServicoRepository();
    }

    @Bean
    OrdemServicoService ordemServicoService(Clientes clientes, Ordens ordens) {
        return new OrdemServicoService(clientes, ordens);
    }

    @Bean
    ClienteMenu clienteMenu(Clientes clientes, OrdemServicoService ordens) {
        return new ClienteMenu(clientes, new ClienteService(), new OrdemServicoMenu(ordens));
    }
}
