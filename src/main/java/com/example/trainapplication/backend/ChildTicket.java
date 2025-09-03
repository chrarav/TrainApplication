package com.example.trainapplication.backend;

import java.util.Date;

public class ChildTicket extends Ticket {

    private double price;


    public ChildTicket(int numberID, String departure, String destination, String classType, double departureTime) {
        super(numberID, departure, destination, classType, departureTime);
    }
}
