package com.example.trainapplication.testers;

import com.example.trainapplication.backend.TicketBuilder;

public class TestTicket {
    public static void main(String[] args) {
        TicketBuilder ticket1 = new TicketBuilder.Builder("Sheffield", "London").setClassType("Economy").build();
        System.out.println(ticket1);
        TicketBuilder ticket2 = new TicketBuilder.Builder("Sheffield", "Leeds").setClassType("FirstClass").build();
        System.out.println(ticket2);
        TicketBuilder ticket3 = new TicketBuilder.Builder("Sheffield", "York").setClassType("Economy").setDepartureTime(12.30).build();
        System.out.println(ticket3);
        TicketBuilder ticket4 = new TicketBuilder.Builder("Sheffield", "Liverpool").setDepartureTime(12.43).setClassType("Economy").build();
        System.out.println(ticket4);

    }
}
