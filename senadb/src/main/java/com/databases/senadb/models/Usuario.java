package com.databases.senadb.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// no tengo que construir el constructor lombok lo hace internamente
// NO ARGS constructor crea un constructor con todos y es como hubiera creado alg
@AllArgsConstructor
@NoArgsConstructor
// Data es una herramienta de lombok que deja hacer getter y setters
@Data
@Table( name = "User")
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Identidificador autoincremento
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;
    @Column(nullable = false, length = 50)
    private String apellido;
    @Column(nullable = false, length = 50)
    private String email;

    
}