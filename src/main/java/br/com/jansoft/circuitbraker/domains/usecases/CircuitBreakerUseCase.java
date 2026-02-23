package br.com.jansoft.circuitbraker.domains.usecases;

import br.com.jansoft.circuitbraker.adapters.out.dtos.ErrorDTO;
import br.com.jansoft.circuitbraker.domains.components.RestClientComponent;
import br.com.jansoft.circuitbraker.ports.in.CircuitBreakerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
class CircuitBreakerUseCase implements CircuitBreakerPort {
    private final RestClientComponent component;

    @Override
    public ResponseEntity<?> getCustomer(Long idCustomer) {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(component.getCustomerById(idCustomer));
        } catch (Exception e) {
            System.err.println("Erro após retries: " + e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorDTO(400, "C001",
                            "Não foi possível recuperar o cliente após múltiplas tentativas"));
        }
    }
}