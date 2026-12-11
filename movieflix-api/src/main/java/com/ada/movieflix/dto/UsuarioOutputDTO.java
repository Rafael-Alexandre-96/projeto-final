package com.ada.movieflix.dto;

import com.ada.movieflix.entity.Usuario;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsuarioOutputDTO {

  private Long id;
  private String nome;
  private Integer idade;
  private String pais;

  public UsuarioOutputDTO(Usuario usuario) {
    this.id = usuario.getId();
    this.nome = usuario.getNome();
    this.idade = usuario.getIdade();
    this.pais = usuario.getPais();
  }

}
