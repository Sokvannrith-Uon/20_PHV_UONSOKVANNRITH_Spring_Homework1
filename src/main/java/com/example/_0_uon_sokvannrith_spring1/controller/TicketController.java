package com.example._0_uon_sokvannrith_spring1.controller;

import com.example._0_uon_sokvannrith_spring1.model.Ticket;
import jakarta.validation.constraints.Email;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class TicketController {
    List<Ticket> tickets = new ArrayList<>();
    AtomicLong atomicLong = new AtomicLong(5L);

    public TicketController() {
        tickets.add(new Ticket(1L, "Bona", "12-12-2025", "PP", "SR", 12.0, true, "Simple", 12));
        tickets.add(new Ticket(2L, "Coca", "12-12-2025", "PP", "SR", 12.0, true, "Medium", 20));
        tickets.add(new Ticket(3L, "String", "12-12-2025", "PP", "SR", 12.0, true, "Ultimate", 30));
    }

    @PostMapping()
    public List<Ticket> creatTicket() {
        return tickets;
    }

    @GetMapping
    public List<Ticket> getAllTicket() {
        return tickets;
    }

    @GetMapping("/{ticket-id}")
    public Ticket getTicketId(@PathVariable("ticket-id") Long ticketId) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId().equals(ticketId)) {
                return ticket;
            }
        }
        return null;
    }

    @DeleteMapping("/{ticket-id}")
    public void deleteTicketById(@PathVariable("ticket-id") Long ticketId) {

        if (
                tickets.removeIf(ticket -> ticket.getTicketId().equals(ticketId))) {
            System.out.println("Delete successfully!");
        }
    }
    @PutMapping("/{update-ticket-id}")
    public Ticket updateTicketById(@PathVariable("update-ticket-id") long ticketId , @RequestBody Ticket request){
        for (Ticket ticket:tickets){
            if (ticket.getTicketId().equals(ticketId)){
                ticket.setPassengerName(request.getPassengerName());
                ticket.setTravelDate(request.getTravelDate());
                ticket.setSourceStation(request.getSourceStation());
                ticket.setDestinationStation(request.getDestinationStation());
                ticket.setPrice(request.getPrice());
                ticket.setPaymentStatus(request.isPaymentStatus());
                ticket.setTicketStatus(request.getTicketStatus());
                ticket.setSeatNumber(request.getSeatNumber());
            }
        }
        return null;
    }

}