package edu.ifba.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Estadio {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
 private UUID id;
 private String nome;
 
 public Estadio(UUID id, String nome) {
    this.id = id;
    this.nome = nome;
}

 public Estadio() {
 }

 public UUID getId() {
    return id;
 }

 public void setId(UUID id) {
    this.id = id;
 }

 public String getNome() {
    return nome;
 }

 public void setNome(String nome) {
    this.nome = nome;
 }


}
