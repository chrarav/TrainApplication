package com.example.trainapplication.backend;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class TicketList {
    private static List<TicketBuilder> ticketList;

    public TicketList() {
        ticketList =new ArrayList<>();
    }


    // helper method to find the index of a specified account
    private int search(int numberIDIn) {
        for (int i = 0; i <= ticketList.size() - 1; i++) {
            int tempNumber = ticketList.get(i).getNumberID();
            if (tempNumber==(numberIDIn))
            {
                return i; // return the index
            }
        }
        return -1;
    }




    // return the total number of items
    public int getTotal() {
        return ticketList.size();
    }


    public TicketBuilder getItem(int numberIDIn) {
        int index = search(numberIDIn);
        if (index != -1) // check that account exists
        {
            return ticketList.get(index);
        }else{
            return null; // no such account
        }
    }



    public List<TicketBuilder> storeDataInList() throws FileNotFoundException {
        String fileName = "C:\\Users\\sc1ca\\IdeaProjects\\TrainApp\\src\\main\\java\\com\\example\\trainapp\\backend\\TicketDatabase";
        Scanner sc = new Scanner(new File(fileName));
        String[] data;
        while (sc.hasNext()) {
            String str = sc.nextLine();
            data = str.split(",");
            ticketList.add( new TicketBuilder.Builder(data[0], data[1]).setClassType(data[2]).setDepartureTime(Double.parseDouble(data[3])).build());
        }
        return ticketList;
    }




    public List<TicketBuilder> filterForDeparture(String departureCity) {
        List<TicketBuilder> filteredList = new ArrayList<>();

        // Ensure the departureCity is not null or empty
        if (departureCity == null || departureCity.trim().isEmpty()) {
            System.out.println("Departure city cannot be empty.");
            return filteredList; // Return empty list for invalid city input
        }

        // Trim the user input to avoid leading/trailing spaces
        departureCity = departureCity.trim();

        // Iterate through the list of tickets
        for (TicketBuilder ticket : ticketList) {
            // Ensure the departure city is not null and trim it for comparison
            String ticketDeparture = ticket.getDeparture();
            if (ticketDeparture != null && ticketDeparture.trim().equalsIgnoreCase(departureCity)) {
                filteredList.add(ticket);
            }
        }

        // Optional: Return a message if no tickets were found
        if (filteredList.isEmpty()) {
            System.out.println("No tickets found for the departure city: " + departureCity);
        }

        return filteredList;
    }


    public List<TicketBuilder> filterForDepartureAndArrival(String departureCity, String arrivalCity) {
        List<TicketBuilder> filteredList = new ArrayList<>();

        // Ensure both cities are not null or empty
        if (departureCity == null || departureCity.trim().isEmpty() || arrivalCity == null || arrivalCity.trim().isEmpty()) {
            System.out.println("Departure and arrival cities cannot be empty.");
            return filteredList;
        }

        // Trim the user input to avoid leading/trailing spaces
        departureCity = departureCity.trim();
        arrivalCity = arrivalCity.trim();

        // Iterate through the list of tickets
        for (TicketBuilder ticket : ticketList) {
            String ticketDeparture = ticket.getDeparture();
            String ticketDestination = ticket.getDestination();

            // Check if both departure and destination match
            if (ticketDeparture != null && ticketDestination != null &&
                    ticketDeparture.trim().equalsIgnoreCase(departureCity) &&
                    ticketDestination.trim().equalsIgnoreCase(arrivalCity)) {
                filteredList.add(ticket);
            }
        }

        return filteredList;
    }


    public void display(){
        for(TicketBuilder ticket : ticketList){
            System.out.println(ticket);
        }
    }




}
