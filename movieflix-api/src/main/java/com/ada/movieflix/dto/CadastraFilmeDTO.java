package com.ada.movieflix.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CadastraFilmeDTO {

  private String titulo;
  private String genero;
  private Integer ano;

}
