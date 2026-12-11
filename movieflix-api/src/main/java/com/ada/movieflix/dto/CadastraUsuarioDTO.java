package com.ada.movieflix.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CadastraUsuarioDTO {

  private String nome;
  private Integer idade;
  private String pais;

}
