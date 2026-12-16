
package service;

import model.Destination;

import java.util.ArrayList;

public class DestinationPairGenerator {

    public ArrayList<Destination> generateDestinations(
            ArrayList<Destination> destinations) {

        ArrayList<Destination> availableDestinations =
                new ArrayList<>();

        for (Destination destination : destinations) {
            availableDestinations.add(destination);
        }

        return availableDestinations;
    }
}
