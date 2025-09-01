package edu.ifba.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Jogo {
   private UUID id;
   private LocalDateTime data;
   private List<Time> timeMandante;
   private List<Time> timeVisitante;
   private Arbitro arbitro;
   private Estadio estadio;
   
   public Jogo(UUID id, LocalDateTime data, List<Time> timeMandante, List<Time> timeVisitante, Arbitro arbitro,
        Estadio estadio) {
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

   public List<Time> getTimeMandante() {
    return timeMandante;
   }

   public void setTimeMandante(List<Time> timeMandante) {
    this.timeMandante = timeMandante;
   }

   public List<Time> getTimeVisitante() {
    return timeVisitante;
   }

   public void setTimeVisitante(List<Time> timeVisitante) {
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
