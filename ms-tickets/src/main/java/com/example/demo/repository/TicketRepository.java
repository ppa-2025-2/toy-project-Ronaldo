package com.example.demo.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.example.demo.repository.entity.Ticket;
import com.example.demo.repository.entity.Ticket.TicketStatus;

public interface TicketRepository extends ListCrudRepository <Ticket, Long> {
    
    List<Ticket> findByCriador (Integer criador);

    List<Ticket> findByResponsavel(Integer responsavel);

    List<Ticket> findBySituacao(TicketStatus situacao);

}
