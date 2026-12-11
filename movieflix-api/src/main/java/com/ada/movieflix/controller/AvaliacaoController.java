package com.ada.movieflix.controller;

import com.ada.movieflix.dto.CadastraAvaliacaoDTO;
import com.ada.movieflix.dto.AvaliacaoOutputDTO;
import com.ada.movieflix.service.AvaliacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

  public  final AvaliacaoService avaliacaoService;

  @GetMapping
  public ResponseEntity<List<AvaliacaoOutputDTO>> listarTodasAvaliacoes() {
    return ResponseEntity
        .status(HttpStatus.OK)
        .contentType(MediaType.APPLICATION_JSON)
        .body(this.avaliacaoService.listarTodasAvaliacoes());
  }

  @PostMapping
  public ResponseEntity<AvaliacaoOutputDTO> cadastrarAvaliacao(
      @RequestBody CadastraAvaliacaoDTO cadastraAvaliacaoDTO
  ) {
    return ResponseEntity
        .status(HttpStatus.CREATED)
        .contentType(MediaType.APPLICATION_JSON)
        .body(this.avaliacaoService.cadastrarAvaliacao(cadastraAvaliacaoDTO));
  }

}
