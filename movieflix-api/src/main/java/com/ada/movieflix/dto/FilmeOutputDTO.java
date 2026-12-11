package com.ada.movieflix.dto;

import com.ada.movieflix.entity.Filme;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class FilmeOutputDTO {

  private Long id;
  private String titulo;
  private String genero;
  private Integer ano;

  public FilmeOutputDTO(Filme filme) {
    this.id = filme.getId();
    this.titulo = filme.getTitulo();
    this.genero = filme.getGenero();
    this.ano = filme.getAno();
  }

}
