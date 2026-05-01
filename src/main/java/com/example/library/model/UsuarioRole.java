package com.example.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class UsuarioRole {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(nullable = false)
    private String name;

    public UsuarioRole() {}

    public UsuarioRole(String name) {
        this.name = name;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}