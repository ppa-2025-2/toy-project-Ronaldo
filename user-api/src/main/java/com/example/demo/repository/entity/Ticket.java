package com.example.demo.repository.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private User responsavel;

    @ManyToOne
    @JoinColumn(name = "criador_id")
    private User criador;

    @ManyToOne
    @JoinColumn(name = "destinatario_id")
    private User destinatario;

    @ManyToMany
    @JoinTable(name = "tickets_observadores",
    joinColumns =  @JoinColumn(name = "tickets_id"), inverseJoinColumns = @JoinColumn(name = "observador_id"))
    private List<User> observadores;

    @Column(nullable = false,length = 255)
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

    public Ticket (User criador, User destinatario, String objeto, String acao, String localizacao, String detalhes) {
        this.criador = criador;
        this.destinatario = destinatario;
        this.objeto = objeto;
        this.acao= acao;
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

    public User getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(User responsavel) {
        this.responsavel = responsavel;
    }

    public User getCriador() {
        return criador;
    }

    public void setCriador(User criador) {
        this.criador = criador;
    }

    public User getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(User destinatario) {
        this.destinatario = destinatario;
    }

    public void setObservadores(List<User> observadores) {
        this.observadores = observadores;
    }

    public List<User> getObservadores() {
        return observadores;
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

    public void setlocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public TicketStatus getsituacao() {
        return situacao;
    }

    public void setsituacao(TicketStatus situacao) {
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

    /* pre update */

    public enum TicketStatus {
        ABERTO,
        PENDENTE,
        FECHADO,
        CANCELADO
    }
}
