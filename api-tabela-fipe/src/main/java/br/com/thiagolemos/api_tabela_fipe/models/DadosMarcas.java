package br.com.thiagolemos.api_tabela_fipe.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosMarcas(
        @JsonAlias("codigo") Integer codigo,
        @JsonAlias("nome") String nome
) {
}

