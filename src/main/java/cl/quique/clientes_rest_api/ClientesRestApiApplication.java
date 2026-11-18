package cl.quique.clientes_rest_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "cl.quique")
public class ClientesRestApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientesRestApiApplication.class, args);
    }
}