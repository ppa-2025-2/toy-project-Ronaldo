package com.example.demo.repository.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.annotation.Nonnull;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity; // Still needed to save the Ticket itself
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "responsavel_id")
    private Integer responsavel;

    @Column(name = "criador_id")
    private Integer criador;

    @Column(name = "destinatario_id")
    private Integer destinatario;

    @ElementCollection
    @CollectionTable(name = "ticket_observadores", joinColumns = @JoinColumn(name = "ticket_id"))
    @Column(name = "observador_id")
    private List<Integer> observadores;

    @Column(nullable = false, length = 255)
    private String objeto;

    @Column(nullable = false, length = 255)
    private String acao;

    @Column(nullable = false, length = 255)
    private String detalhes;

    @Column(nullable = false, length = 255)
    private String localizacao;

    @Enumerated(EnumType.STRING)
    @Nonnull
    private TicketStatus situacao;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Ticket(Integer criador, Integer destinatario, Integer responsavel, List<Integer> observadores, String objeto, String acao, String localizacao,
            String detalhes) {
        this.criador = criador;
        this.destinatario = destinatario;
        this.responsavel = responsavel;
        this.observadores = observadores;
        this.objeto = objeto;
        this.acao = acao;
        this.localizacao = localizacao;
        this.detalhes = detalhes;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.situacao = TicketStatus.ABERTO;
    }

    public Ticket() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Integer responsavel) {
        this.responsavel = responsavel;
    }

    public Integer getCriador() {
        return criador;
    }

    public void setCriador(Integer criador) {
        this.criador = criador;
    }

    public Integer getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Integer destinatario) {
        this.destinatario = destinatario;
    }

    public List<Integer> getObservadores() {
        return observadores;
    }

    public void setObservadores(List<Integer> observadores) {
        this.observadores = observadores;
    }

    public String getObjeto() {
        return objeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
    }

    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }

    public String getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public TicketStatus getSituacao() {
        return situacao;
    }

    public void setSituacao(TicketStatus situacao) {
        this.situacao = situacao;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public enum TicketStatus {
        ABERTO,
        PENDENTE,
        FECHADO,
        CANCELADO
    }
}
