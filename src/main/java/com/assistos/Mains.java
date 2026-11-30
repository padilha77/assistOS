package com.assistos;

import com.assistos.application.ClienteService;
import com.assistos.application.OrdemServicoService;
import com.assistos.application.port.Clientes;
import com.assistos.application.port.Ordens;
import com.assistos.adapter.terminal.ClienteMenu;
import com.assistos.adapter.terminal.OrdemServicoMenu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWebApplication;
import org.springframework.boot.CommandLineRunner;

@org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
@SpringBootApplication
public class Mains {
    public static void main(String[] args) {
        SpringApplication.run(Mains.class, args);
    }

    @Bean
    @ConditionalOnNotWebApplication
    @org.springframework.context.annotation.Profile("!test")
    CommandLineRunner terminal(ClienteMenu menu) {
        return args -> menu.menuCliente();
    }

    @Bean
    ClienteService clienteService(Clientes clientes) {
        return new ClienteService(clientes);
    }

    @Bean
    OrdemServicoService ordemServicoService(Clientes clientes, Ordens ordens) {
        return new OrdemServicoService(clientes, ordens);
    }

    @Bean
    ClienteMenu clienteMenu(ClienteService clientes, OrdemServicoService ordens) {
        return new ClienteMenu(clientes, new OrdemServicoMenu(ordens));
    }
}
