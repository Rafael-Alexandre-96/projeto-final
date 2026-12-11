package com.ada.movieflix.service;

import com.ada.movieflix.dto.AvaliacaoOutputDTO;
import com.ada.movieflix.dto.CadastraAvaliacaoDTO;
import com.ada.movieflix.dto.CadastraFilmeDTO;
import com.ada.movieflix.dto.FilmeOutputDTO;
import com.ada.movieflix.entity.Avaliacao;
import com.ada.movieflix.entity.Filme;
import com.ada.movieflix.entity.Usuario;
import com.ada.movieflix.repository.AvaliacaoRepository;
import com.ada.movieflix.repository.FilmeRepository;
import com.ada.movieflix.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoService {

  private final AvaliacaoRepository avaliacaoRepository;
  private final FilmeRepository filmeRepository;
  private final UsuarioRepository usuarioRepository;

  public List<AvaliacaoOutputDTO> listarTodasAvaliacoes() {
    return this.avaliacaoRepository.findAll().stream().map(AvaliacaoOutputDTO::new).toList();
  }

  @Transactional
  public AvaliacaoOutputDTO cadastrarAvaliacao(CadastraAvaliacaoDTO cadastraAvaliacaoDTO) {
    Filme filme = this.filmeRepository.findById(cadastraAvaliacaoDTO.getIdFilme()).orElseThrow();
    Usuario usuario = this.usuarioRepository.findById(cadastraAvaliacaoDTO.getIdUsuario()).orElseThrow();

    return new AvaliacaoOutputDTO(this.avaliacaoRepository.save(Avaliacao.builder()
        .usuario(usuario)
        .filme(filme)
        .rating(cadastraAvaliacaoDTO.getRating())
        .dataAvaliacao(LocalDateTime.now(ZoneOffset.UTC))
        .build()
    ));
  }

}
