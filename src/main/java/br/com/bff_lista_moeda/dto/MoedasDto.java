package br.com.bff_lista_moeda.dto;

public record MoedasDto(
        int codigo_bacen,
        String sigla,
        String descricao
) {
}
