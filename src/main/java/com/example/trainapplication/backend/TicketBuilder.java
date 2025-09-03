package com.example.trainapplication.backend;

public  class TicketBuilder {

    private final int numberID;
    private final String departure;
    private final String destination;
    private final String classType;//economy, first
    private final double departureTime;
    private static int runningIDnumber=1;



public static class Builder{
    private final int numberID;
    private final String departure;
    private final String destination;
    private String classType;
    private double departureTime;

    public Builder( String departure, String destination){
        this.numberID=runningIDnumber;
        this.departure=departure;
        this.destination=destination;
        runningIDnumber++;
    }

    public Builder setClassType(String classType){
        this.classType=classType;
        return this;
    }

    public Builder setDepartureTime(double departureTime){
        this.departureTime=departureTime;
        return this;
    }

    public TicketBuilder build(){
        return new TicketBuilder(this);
    }
}

private TicketBuilder(Builder builder){
    numberID=builder.numberID;
    departure=builder.departure;
    destination=builder.destination;
    classType=builder.classType;
    departureTime=builder.departureTime;
}

    @Override
    public String toString() {
        return "Ticket{" +
                "number=" + numberID +
                ", departure='" + departure + '\'' +
                ", destination='" + destination + '\'' +
                ", classType='" + classType + '\'' +
                ", departureTime=" + departureTime +
                '}';
    }


    public int getNumberID() {
        return numberID;
    }

    public String getDeparture() {
        return departure;
    }

    public String getDestination() {
        return destination;
    }

    public String getClassType() {
        return classType;
    }

    public double getDepartureTime() {
        return departureTime;
    }

    public static int getRunningIDnumber() {
        return runningIDnumber;
    }
}
