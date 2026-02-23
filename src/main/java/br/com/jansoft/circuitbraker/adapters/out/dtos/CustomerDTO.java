package br.com.jansoft.circuitbraker.adapters.out.dtos;

import java.io.Serializable;

public record CustomerDTO(
        Long id_cliente,
        String cpf_cnpj_cliente,
        String nome_cliente,
        String tipo_cliente
) implements Serializable {}