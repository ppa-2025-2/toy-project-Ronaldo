package com.example.demo.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.example.demo.repository.entity.Ticket;
import com.example.demo.repository.entity.Ticket.TicketStatus;
import com.example.demo.repository.entity.User;

public interface TicketRepository extends ListCrudRepository <Ticket, Long> {
    
    List<Ticket> findByCriador (User criador);

    List<Ticket> findByResponsavel(User responsavel);

    List<Ticket> findBySituacao(TicketStatus situacao);

}
