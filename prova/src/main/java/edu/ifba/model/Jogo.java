package edu.ifba.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Jogo {
   private UUID id;
   private LocalDateTime data;
   private Time timeMandante;
   private Time timeVisitante;
   private Arbitro arbitro;
   private Estadio estadio;
   
   public Jogo(UUID id, LocalDateTime data, Time timeMandante, Time timeVisitante, Arbitro arbitro, Estadio estadio) {
      this.id = id;
      this.data = data;
      this.timeMandante = timeMandante;
      this.timeVisitante = timeVisitante;
      this.arbitro = arbitro;
      this.estadio = estadio;
   }
   public Jogo() {
   }
   public UUID getId() {
      return id;
   }
   public void setId(UUID id) {
      this.id = id;
   }
   public LocalDateTime getData() {
      return data;
   }
   public void setData(LocalDateTime data) {
      this.data = data;
   }
   public Time getTimeMandante() {
      return timeMandante;
   }
   public void setTimeMandante(Time timeMandante) {
      this.timeMandante = timeMandante;
   }
   public Time getTimeVisitante() {
      return timeVisitante;
   }
   public void setTimeVisitante(Time timeVisitante) {
      this.timeVisitante = timeVisitante;
   }
   public Arbitro getArbitro() {
      return arbitro;
   }
   public void setArbitro(Arbitro arbitro) {
      this.arbitro = arbitro;
   }
   public Estadio getEstadio() {
      return estadio;
   }
   public void setEstadio(Estadio estadio) {
      this.estadio = estadio;
   }
   
   


    
}
