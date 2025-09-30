package com.example.demo.domain.stereotype;

import com.example.demo.controller.dto.NewTicketDTO;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.entity.Ticket;
import com.example.demo.repository.entity.User;

@Business
public class TicketBusiness {

    private  TicketRepository ticketRepository;
    private  UserRepository userRepository;

    public TicketBusiness(TicketRepository ticketRepository, UserRepository userRepository){
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public Ticket createTicket(NewTicketDTO dto) {
        User criador = userRepository.findById(dto.criador()).orElseThrow();
        User destinatario = userRepository.findById(dto.destinatario()).orElseThrow();
        String objeto = dto.objeto();
        String acao = dto.acao();
        String detalhes = dto.detalhes();
        String localizacao = dto.localizacao();
        
        Ticket ticket = new Ticket(criador, destinatario, objeto, acao, localizacao, detalhes);

        return ticketRepository.save(ticket);
    }

    /* public void atualizarSituacao() {

    } */
}
