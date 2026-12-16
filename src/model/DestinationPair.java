
package model;

public class DestinationPair {

    private Destination firstDestination;
    private Destination secondDestination;

    public DestinationPair(Destination firstDestination,
                           Destination secondDestination) {

        this.firstDestination = firstDestination;
        this.secondDestination = secondDestination;
    }

    public Destination getFirstDestination() {
        return firstDestination;
    }

    public Destination getSecondDestination() {
        return secondDestination;
    }
}
