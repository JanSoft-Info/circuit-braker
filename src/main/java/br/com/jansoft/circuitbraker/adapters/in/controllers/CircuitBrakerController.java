package br.com.jansoft.circuitbraker.adapters.in.controllers;

import br.com.jansoft.circuitbraker.ports.in.CircuitBreakerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static br.com.jansoft.circuitbraker.commons.Constants.HTTP_CONTENT_TYPE;

@RestController
@RequiredArgsConstructor
@RequestMapping("/circuitbreaker")
public class CircuitBrakerController {
    private final CircuitBreakerPort port;

    @GetMapping(value = "/customers/{idCustomer}", produces = HTTP_CONTENT_TYPE)
    public ResponseEntity<?> getCustomerById(@PathVariable Long idCustomer) {
        return port.getCustomer(idCustomer);
    }
}