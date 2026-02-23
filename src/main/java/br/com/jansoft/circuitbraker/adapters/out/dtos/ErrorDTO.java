package br.com.jansoft.circuitbraker.adapters.out.dtos;

public record ErrorDTO(
        int responseCode,
        String errorCode,
        String message
) {}