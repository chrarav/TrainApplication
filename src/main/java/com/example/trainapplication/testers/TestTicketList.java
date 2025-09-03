package com.example.trainapplication.testers;


import com.example.trainapplication.backend.TicketBuilder;
import com.example.trainapplication.backend.TicketList;

import java.io.FileNotFoundException;
import java.util.List;


public class TestTicketList {

    public static void main(String[] args) throws FileNotFoundException {
        TicketList ticketList = new TicketList();
        ticketList.storeDataInList();
        ticketList.display();
        System.out.println(ticketList.getTotal());

        System.out.println("------------------------------------------");

        List<TicketBuilder> filteredListDeparture1 = ticketList.filterForDeparture("london");
        System.out.println(filteredListDeparture1);
        List<TicketBuilder> filteredListDeparture2 = ticketList.filterForDeparture("Sheffield");
        System.out.println(filteredListDeparture2);
        List<TicketBuilder> filteredListDeparture3= ticketList.filterForDeparture("Derby");
        System.out.println(filteredListDeparture3);
        List<TicketBuilder> filteredListDeparture4= ticketList.filterForDeparture(null);


    }
}
