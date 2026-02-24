package com.projetobiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetobiblioteca.entities.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long>{

}
