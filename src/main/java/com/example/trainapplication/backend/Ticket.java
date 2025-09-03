package com.example.trainapplication.backend;

public abstract class Ticket {
    private final int numberID;
    private final String departure;
    private final String destination;
    private final String classType;//economy, first
    private final double departureTime;
    private static int runningIDnumber=1;

    public Ticket(int numberID, String departure, String destination, String classType, double departureTime) {
        this.numberID = numberID;
        this.departure = departure;
        this.destination = destination;
        this.classType = classType;
        this.departureTime = departureTime;
    }
}
