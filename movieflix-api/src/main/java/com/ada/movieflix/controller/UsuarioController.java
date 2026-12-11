package com.ada.movieflix.controller;

import com.ada.movieflix.dto.CadastraUsuarioDTO;
import com.ada.movieflix.dto.UsuarioOutputDTO;
import com.ada.movieflix.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuarios")
public class UsuarioController {

  public  final UsuarioService usuarioService;

  @GetMapping
  public ResponseEntity<List<UsuarioOutputDTO>> listarTodosUsuarios() {
    return ResponseEntity
        .status(HttpStatus.OK)
        .contentType(MediaType.APPLICATION_JSON)
        .body(this.usuarioService.listarTodosUsuarios());
  }

  @PostMapping
  public ResponseEntity<UsuarioOutputDTO> cadastrarUsuario(
      @RequestBody CadastraUsuarioDTO cadastraUsuarioDTO
  ) {
    return ResponseEntity
        .status(HttpStatus.CREATED)
        .contentType(MediaType.APPLICATION_JSON)
        .body(this.usuarioService.cadastrarUsuario(cadastraUsuarioDTO));
  }

}
