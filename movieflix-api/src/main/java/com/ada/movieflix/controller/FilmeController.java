package com.ada.movieflix.controller;

import java.util.List;

import com.ada.movieflix.dto.CadastraFilmeDTO;
import com.ada.movieflix.dto.FilmeOutputDTO;
import com.ada.movieflix.service.FilmeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/filmes")
public class FilmeController {

  public  final FilmeService filmeService;

  @GetMapping
  public ResponseEntity<List<FilmeOutputDTO>> listarTodosFilmes() {
    return ResponseEntity
        .status(HttpStatus.OK)
        .contentType(MediaType.APPLICATION_JSON)
        .body(this.filmeService.listarTodosFilmes());
  }

  @PostMapping
  public ResponseEntity<FilmeOutputDTO> cadastrarFilme(
      @RequestBody CadastraFilmeDTO cadastraFilmeDTO
  ) {
    return ResponseEntity
        .status(HttpStatus.CREATED)
        .contentType(MediaType.APPLICATION_JSON)
        .body(this.filmeService.cadastrarFilme(cadastraFilmeDTO));
  }

}
