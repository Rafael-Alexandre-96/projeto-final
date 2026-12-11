package com.ada.movieflix.repository;

import com.ada.movieflix.entity.Avaliacao;
import com.ada.movieflix.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
}
