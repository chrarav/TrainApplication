package com.example.trainapplication.backend;

import java.util.Date;

public class StudentTicket extends Ticket{
    private double ticket;


    public StudentTicket(int numberID, String departure, String destination, String classType, double departureTime) {
        super(numberID, departure, destination, classType, departureTime);
    }
}
