package br.com.jansoft.circuitbraker.domains.components;

import br.com.jansoft.circuitbraker.adapters.out.dtos.CustomerDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class RestClientComponent {
    private final RestClient restClient;

    @Retryable
    @ConcurrencyLimit(10)
    public CustomerDTO getCustomerById(Long idCustomer) {
        System.out.println("Executando chamada externa...");
        return restClient.get()
                .uri("/customers/{idCustomer}", Map.of("idCustomer", idCustomer))
                .header("CustomHeader", "meu_valor")
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        (req, res) -> {throw new RuntimeException("Cliente não encontrado");})
                .onStatus(HttpStatusCode::is5xxServerError,
                        (req, res) -> {throw new RuntimeException("Erro no servidor externo");})
                .body(CustomerDTO.class);
    }
}