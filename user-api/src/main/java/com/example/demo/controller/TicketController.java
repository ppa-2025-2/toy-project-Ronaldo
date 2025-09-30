package com.example.demo.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.controller.dto.NewTicketDTO;
import com.example.demo.domain.stereotype.TicketBusiness;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.entity.Ticket;


@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {

    private TicketBusiness ticketBusiness;
    private TicketRepository ticketRepository;

    

    public TicketController(TicketBusiness ticketBusiness, TicketRepository ticketRepository) {
        this.ticketBusiness = ticketBusiness;
        this.ticketRepository = ticketRepository;
    }

    @PostMapping
    public void newTicket(@RequestBody  NewTicketDTO dto){
        ticketBusiness.createTicket(dto);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Ticket>> getTickets(){
        return ResponseEntity.ok(ticketRepository.findAll());
        }
    }
    

