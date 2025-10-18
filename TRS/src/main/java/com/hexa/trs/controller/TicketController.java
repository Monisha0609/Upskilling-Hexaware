package com.hexa.trs.controller;

import com.hexa.trs.dto.TicketDto;
import com.hexa.trs.model.Ticket;
import com.hexa.trs.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ticket")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/add/{customerId}")
    public Ticket postTicket(@PathVariable int customerId,
                             @Valid @RequestBody TicketDto ticketDto){
        return ticketService.add(customerId, ticketDto);
    }


}