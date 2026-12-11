package com.ada.movieflix.service;

import com.ada.movieflix.dto.CadastraUsuarioDTO;
import com.ada.movieflix.dto.UsuarioOutputDTO;
import com.ada.movieflix.entity.Usuario;
import com.ada.movieflix.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

  private final UsuarioRepository usuarioRepository;

  public List<UsuarioOutputDTO> listarTodosUsuarios() {
    return this.usuarioRepository.findAll().stream().map(UsuarioOutputDTO::new).toList();
  }

  @Transactional
  public UsuarioOutputDTO cadastrarUsuario(CadastraUsuarioDTO cadastraUsuarioDTO) {
    return new UsuarioOutputDTO(this.usuarioRepository.save(Usuario.builder()
        .nome(cadastraUsuarioDTO.getNome())
        .pais(cadastraUsuarioDTO.getPais())
        .idade(cadastraUsuarioDTO.getIdade())
        .build()
    ));
  }

}
