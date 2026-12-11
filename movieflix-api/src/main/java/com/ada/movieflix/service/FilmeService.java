package com.ada.movieflix.service;

import com.ada.movieflix.dto.CadastraFilmeDTO;
import com.ada.movieflix.dto.FilmeOutputDTO;
import com.ada.movieflix.entity.Filme;
import com.ada.movieflix.repository.FilmeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmeService {

  private final FilmeRepository filmeRepository;

  public List<FilmeOutputDTO> listarTodosFilmes() {
    return this.filmeRepository.findAll().stream().map(FilmeOutputDTO::new).toList();
  }

  @Transactional
  public FilmeOutputDTO cadastrarFilme(CadastraFilmeDTO cadastraFilmeDTO) {
    return new FilmeOutputDTO(this.filmeRepository.save(Filme.builder()
        .titulo(cadastraFilmeDTO.getTitulo())
        .genero(cadastraFilmeDTO.getGenero())
        .ano(cadastraFilmeDTO.getAno())
        .build()
    ));
  }

}
