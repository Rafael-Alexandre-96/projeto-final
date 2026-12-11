package com.ada.movieflix.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CadastraAvaliacaoDTO {

  private Long idFilme;
  private Long idUsuario;
  private Double rating;

}
