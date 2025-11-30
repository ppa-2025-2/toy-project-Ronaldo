package com.example.demo.domain.stereotype;

import java.util.List;

import com.example.demo.controller.dto.NewTicketDTO;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.entity.Ticket;

@Business
public class TicketBusiness {

    private  TicketRepository ticketRepository;

    public TicketBusiness(TicketRepository ticketRepository){
        this.ticketRepository = ticketRepository;
    }

    public Ticket createTicket(NewTicketDTO dto) {
        int criador = dto.criador();
        int destinatario = dto.destinatario();
        int responsavel = dto.responsavel();
        List<Integer> observadores = dto.observadores();
        String objeto = dto.objeto();
        String acao = dto.acao();
        String detalhes = dto.detalhes();
        String localizacao = dto.localizacao();
        
        Ticket ticket = new Ticket(criador, destinatario, responsavel, observadores, objeto, acao, localizacao, detalhes);

        return ticketRepository.save(ticket);
    }

    /* public void atualizarSituacao() {

    } */
}
