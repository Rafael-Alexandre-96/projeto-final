package com.ada.movieflix.dto;

import com.ada.movieflix.entity.Avaliacao;
import com.ada.movieflix.entity.Filme;
import com.ada.movieflix.entity.Usuario;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Optional;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class AvaliacaoOutputDTO {

  private Long id;
  private FilmeOutputDTO filme;
  private UsuarioOutputDTO usuario;
  private Double rating;
  private LocalDateTime dataAvaliacao;

  public AvaliacaoOutputDTO(Avaliacao avaliacao) {
    this.id = avaliacao.getId();
    this.filme = new FilmeOutputDTO(avaliacao.getFilme());
    this.usuario = new UsuarioOutputDTO(avaliacao.getUsuario());
    this.rating = avaliacao.getRating();
    this.dataAvaliacao = avaliacao.getDataAvaliacao();
  }

}
