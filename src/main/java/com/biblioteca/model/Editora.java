package com.biblioteca.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Editora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String endereco;
}