package com.example.demo.controller.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public record NewTicketDTO ( 
    
    @NotBlank(message = "O campo criador é obrigatório")
    Integer criador,

    @NotBlank(message = "O campo responsavel é obrigatório")
    Integer responsavel,

    @NotBlank(message = "O campo destinatário é obrigatório")
    Integer destinatario,

    List<Integer> observadores,
    
    @NotBlank(message = "O objeto do ticket é obrigatório")
    String objeto,

    @NotBlank(message = "o local é obrigatório")
    String localizacao,

    @NotBlank(message = "descrever os detalhes é obrigatório")
    String detalhes,

    @NotBlank(message = "A ação é obrigatória")
    String acao
){}

    
