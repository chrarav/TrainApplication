package com.example.trainapplication.gui;


import com.example.trainapplication.backend.TicketBuilder;
import com.example.trainapplication.backend.TicketList;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.FileNotFoundException;
import java.util.List;

public class FrontPage extends Application
{
    // create an object of the Oblong class as an attribute
    private static TicketList ticketList = new TicketList();

    @Override
    public void start(Stage stage) throws FileNotFoundException {
        ticketList.storeDataInList();

        // create and configure text fields for input
        TextField departureField = new TextField();
        departureField.setMaxWidth(100);

        TextField arrivalField = new TextField();
        arrivalField.setMaxWidth(100);


        // create and configure a non-editable text area to display the results
        TextArea display = new TextArea();
        display.setEditable(false);
        display.setMinSize(350,50);
        display.setMaxSize(350,50);


        // create and configure Labels for the text fields
        Label departureCity = new Label("Departure");
        departureCity.setTextFill(Color.RED);
        departureCity.setFont(Font.font("Verdana", 10));

        Label arrivalCity= new Label("Arrival");
        arrivalCity.setTextFill(Color.BLUE);
        arrivalCity.setFont(Font.font("Verdana", 10));

        // create and configure a button to perform the calculations
        Button showTicketsButton = new Button();
        showTicketsButton.setText("Show Tickets");
        showTicketsButton.setOnAction(e->{

        });


        // create and configure a button to perform the calculations
        Button searchButton = new Button();
        searchButton.setText("Search");

        searchButton.setOnAction(e -> {
            String departure = departureField.getText().trim();
            String arrival = arrivalField.getText().trim();

            // Validate input: Check if departure and arrival are empty
            if (departure.isEmpty() || arrival.isEmpty()) {
                display.setText("Departure and arrival must be entered.");
                return;  // Exit early if the input is invalid
            }

            // Get filtered tickets based on both departure and arrival cities
            List<TicketBuilder> list = ticketList.filterForDepartureAndArrival(departure, arrival);  // Use the new filter method
            display.clear();

            if (list.isEmpty()) {
                display.setText("No tickets found for this route.");
            } else {
                for (int i=0; i<list.size(); i++) {
                    display.appendText(list.get(i).toString());
                }
            }
        });



        // create and configure an HBox for the labels and text inputs
        HBox inputComponents = new HBox(10);
        inputComponents.setAlignment(Pos.CENTER);
        inputComponents.getChildren().addAll(departureCity, departureField, arrivalCity, arrivalField);

        // create and configure a vertical container to hold all the components
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(inputComponents, searchButton, showTicketsButton, display);

        // create a new scene and add it to the stage
        Scene scene = new Scene(root, 550, 450);
        stage.setScene(scene);
        stage.setTitle("Train Application");
        stage.show();
    }

    public static void main(String[] args)
    {


        launch(args);
    }

}

