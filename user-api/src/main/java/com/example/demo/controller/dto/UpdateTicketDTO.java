package com.example.demo.controller.dto;

import java.time.LocalDateTime;

import com.example.demo.repository.entity.Ticket.TicketStatus;

public class UpdateTicketDTO {
    private TicketStatus status;
    private LocalDateTime updateAt;
    private String detalhes;

    public TicketStatus getStatus() {
        return status;
    }
    public void setStatus(TicketStatus status) {
        this.status = status;
    }
    public LocalDateTime getUpdateAt() {
        return updateAt;
    }
    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }
    public String getDetalhes() {
        return detalhes;
    }
    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }   

}
