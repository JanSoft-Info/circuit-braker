package br.com.jansoft.circuitbraker.ports.in;

import org.springframework.http.ResponseEntity;

public interface CircuitBreakerPort {
    ResponseEntity<?> getCustomer(Long idCustomer);
}