
package cl.quique.rest.controller;

import cl.quique.rest.client.ClienteSoapClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteSoapClient clienteSoapClient;

    public ClienteController(ClienteSoapClient clienteSoapClient) {
        this.clienteSoapClient = clienteSoapClient;
    }

    @GetMapping("/{id}")
    public Map<String, Object> consultarCliente(@PathVariable Long id) {

        String respuesta = clienteSoapClient.consultarCliente(id);

        return Map.of(
                "id", id,
                "resultado", respuesta
        );
    }
}
