package com.example._0_uon_sokvannrith_spring1.controller;

import com.example._0_uon_sokvannrith_spring1.model.Ticket;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class TicketController {
    List<Ticket> tickets = new ArrayList<>();
    AtomicLong atomicLong = new AtomicLong(4L);

    public TicketController() {
        tickets.add(new Ticket(1L, "Bona", "12-12-2025", "PP", "SR", 12.0, true, "Simple", 12));
        tickets.add(new Ticket(2L, "Coca", "12-12-2025", "PP", "SR", 12.0, true, "Medium", 20));
        tickets.add(new Ticket(3L, "String", "12-12-2025", "PP", "SR", 12.0, true, "Ultimate", 30));
    }

    @PostMapping("/{Create-ticket}")
    public Ticket creatTicket(@RequestBody Ticket ticketRe) {
        Ticket ticket= new Ticket(atomicLong.getAndIncrement(),ticketRe.getPassengerName(),ticketRe.getTravelDate(),ticketRe.getSourceStation(),ticketRe.getDestinationStation(),ticketRe.getPrice(),ticketRe.isPaymentStatus(),ticketRe.getTicketStatus(),ticketRe.getSeatNumber());
        tickets.add(ticket);
        return ticket;
    }

    @GetMapping("getall/v1")
    public List<Ticket> getAllTicket() {
        return tickets;
    }

    @GetMapping("/{search-ticket-id}")
    public Ticket getTicketId(@PathVariable("search-ticket-id") Long ticketId) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId().equals(ticketId)) {
                return ticket;
            }
        }
        return null;
    }

    @DeleteMapping("/{delete-ticket-id}")
    public void deleteTicketById(@PathVariable("delete-ticket-id") Long ticketId) {
                tickets.removeIf(ticket -> ticket.getTicketId().equals(ticketId));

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
    @GetMapping("/{filterTicket}")
    public List<Ticket> filterTickets(@RequestParam Ticket status,Ticket travelDate){
        for(Ticket ticket:tickets){
            if (ticket.getTicketStatus().equals(status)&&ticket.getTravelDate().equals(travelDate)){
                tickets.add(ticket);
            }
        }
        return tickets;
    }


}