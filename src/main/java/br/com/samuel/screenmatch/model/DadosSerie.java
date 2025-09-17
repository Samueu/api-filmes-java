package br.com.samuel.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie (@JsonAlias("Title") String titulo,
                          @JsonAlias("totalSeansons") Integer totalTemporadas,
                          @JsonAlias("imdbRating") String avaliacaoa)
                          {
}
