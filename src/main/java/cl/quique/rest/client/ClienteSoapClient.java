
package cl.quique.rest.client;

import cl.quique.soap.clientes.ClienteSoapService;
import cl.quique.soap.clientes.ClienteSoapService_Service;

import jakarta.xml.ws.BindingProvider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ClienteSoapClient {

    @Value("${soap.clientes.endpoint}")
    private String endpoint;

    public String consultarCliente(Long idCliente) {

        ClienteSoapService_Service service =
                new ClienteSoapService_Service();

        ClienteSoapService port =
                service.getClienteSoapPort();

        BindingProvider bindingProvider =
                (BindingProvider) port;

        bindingProvider.getRequestContext().put(
                BindingProvider.ENDPOINT_ADDRESS_PROPERTY,
                endpoint
        );

        return port.consultarCliente(idCliente);
    }
}
