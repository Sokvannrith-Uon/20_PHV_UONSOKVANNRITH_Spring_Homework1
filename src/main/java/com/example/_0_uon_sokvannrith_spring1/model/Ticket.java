package com.example._0_uon_sokvannrith_spring1.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
        private Long ticketId;
        private String passengerName;
        private String travelDate;
        private String sourceStation;
        private String destinationStation;
        private double price ;
        private boolean paymentStatus;
        private String ticketStatus;
        private int seatNumber;
}