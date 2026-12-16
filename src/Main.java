
import database.DBConnection;

import dao.DestinationDAO;
import dao.HotelDAO;
import dao.AttractionDAO;
import dao.TravelRouteDAO;

import model.Destination;
import model.Hotel;
import model.Attraction;
import model.TravelRoute;
import model.TripPreferences;
import model.TripEstimate;
import model.User;

import service.TripOptimizationEngine;
import service.AuthService;
import service.TripService;
import service.SavedTripService;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthService authService = new AuthService();
        TripService tripService = new TripService();
        SavedTripService savedTripService = new SavedTripService();

        boolean applicationRunning = true;

        System.out.println("======================================");
        System.out.println("              TRIPSPHERE");
        System.out.println("  SMART TRAVEL OPTIMISATION SYSTEM");
        System.out.println("======================================");

        try {

            while (applicationRunning) {

                User loggedInUser = null;

                // LOGIN AND REGISTRATION

                while (loggedInUser == null && applicationRunning) {

                    System.out.println("\n======================================");
                    System.out.println("          WELCOME TO TRIPSPHERE");
                    System.out.println("======================================");

                    System.out.println("1. Login");
                    System.out.println("2. Register");
                    System.out.println("3. Exit");

                    System.out.print("Enter your choice: ");

                    String choice = sc.nextLine().trim();

                    switch (choice) {

                        case "1":

                            System.out.print("Enter username: ");
                            String loginUsername = sc.nextLine().trim();

                            System.out.print("Enter password: ");
                            String loginPassword = sc.nextLine();

                            loggedInUser = authService.login(
                                    loginUsername,
                                    loginPassword
                            );

                            if (loggedInUser == null) {

                                System.out.println(
                                        "Invalid username or password, "
                                        + "or account is inactive.");

                            } else {

                                System.out.println(
                                        "\nWelcome, "
                                        + loggedInUser.getFullName()
                                        + "!");
                            }

                            break;

                        case "2":

                            System.out.println("\n======================================");
                            System.out.println("          USER REGISTRATION");
                            System.out.println("======================================");

                            System.out.print("Enter full name: ");
                            String fullName = sc.nextLine().trim();

                            System.out.print("Enter username: ");
                            String username = sc.nextLine().trim();

                            System.out.print("Enter email: ");
                            String email = sc.nextLine().trim();

                            String password;

                            while (true) {

                                System.out.print("Enter password: ");
                                password = sc.nextLine();

                                if (password.length() < 8) {

                                    System.out.println(
                                            "Password is not long enough! "
                                            + "Please enter at least 8 characters.");

                                } else {
                                    break;
                                }
                            }

                            System.out.print("Confirm password: ");
                            String confirmPassword = sc.nextLine();

                            while (!password.equals(confirmPassword)) {

                                System.out.println(
                                        "Passwords do not match! "
                                        + "Please try again.");

                                System.out.print("Confirm password: ");
                                confirmPassword = sc.nextLine();
                            }

                            System.out.println(
                                    "\n" + authService.register(
                                            fullName,
                                            username,
                                            email,
                                            password
                                    )
                            );

                            break;

                        case "3":

                            applicationRunning = false;

                            System.out.println(
                                    "Thank you for using TripSphere!");

                            break;

                        default:

                            System.out.println(
                                    "Invalid choice! Please try again.");
                    }
                }

                if (!applicationRunning) {
                    break;
                }

                if ("ADMIN".equalsIgnoreCase(loggedInUser.getRole())) { adminMenu(sc); continue; }
                // LOGGED-IN USER MENU

                boolean userSessionActive = true;

                while (userSessionActive && applicationRunning) {

                    System.out.println("\n======================================");
                    System.out.println("          TRIPSPHERE USER MENU");
                    System.out.println("======================================");

                    System.out.println("1. Plan a New Trip");
                    System.out.println("2. View My Saved Trips");
                    System.out.println("3. Logout");

                    System.out.print("Enter your choice: ");

                    String menuChoice = sc.nextLine().trim();

                    switch (menuChoice) {

                        // VIEW SAVED TRIPS

                        case "2":

                            savedTripService.viewSavedTrips(
                                    sc,
                                    loggedInUser.getUserId()
                            );

                            break;

                        // LOGOUT

                        case "3":

                            userSessionActive = false;

                            System.out.println(
                                    "\nLogged out successfully!");

                            break;

                        // PLAN A NEW TRIP

                        case "1":

                            Connection connection =
                                    DBConnection.getConnection();

                            if (connection == null) {

                                System.out.println(
                                        "Unable to connect to database.");

                                break;
                            }

                            try {

                                // LOAD DATABASE RECORDS

                                DestinationDAO destinationDAO =
                                        new DestinationDAO();

                                HotelDAO hotelDAO =
                                        new HotelDAO();

                                AttractionDAO attractionDAO =
                                        new AttractionDAO();

                                TravelRouteDAO routeDAO =
                                        new TravelRouteDAO();

                                ArrayList<Destination> destinations =
                                        destinationDAO.getAllDestinations();

                                ArrayList<Hotel> hotels =
                                        hotelDAO.getAllHotels();

                                ArrayList<Attraction> attractions =
                                        attractionDAO.getAllAttractions();

                                ArrayList<TravelRoute> routes =
                                        routeDAO.getAllRoutes();

                                System.out.println(
                                        "\nDatabase records loaded successfully!");

                                System.out.println(
                                        "Destinations: " + destinations.size());

                                System.out.println(
                                        "Hotels: " + hotels.size());

                                System.out.println(
                                        "Attractions: " + attractions.size());

                                System.out.println(
                                        "Travel routes: " + routes.size());

                                // GET USER PREFERENCES

                                TripPreferences preferences =
                                        TripInput.getUserPreferences(sc);

                                // OPTIMISE DESTINATIONS

                                System.out.println("\n======================================");
                                System.out.println("       FINDING YOUR DESTINATIONS");
                                System.out.println("======================================");

                                TripOptimizationEngine engine =
                                        new TripOptimizationEngine();

                                ArrayList<TripEstimate> recommendations =
                                        engine.optimizeTrips(
                                                preferences,
                                                destinations,
                                                hotels,
                                                attractions,
                                                routes
                                        );

                                // DISPLAY RECOMMENDATIONS

                                System.out.println("\n======================================");
                                System.out.println("       TRIP RECOMMENDATIONS");
                                System.out.println("======================================");

                                if (recommendations.isEmpty()) {

                                    System.out.println(
                                            "No destinations match your preferences, "
                                            + "budget and duration.");

                                } else {

                                    int rank = 1;

                                    for (TripEstimate trip : recommendations) {

                                        System.out.println(
                                                "\n--------------------------------------");

                                        System.out.println("RANK: " + rank);

                                        System.out.println(
                                                "Destination: "
                                                + trip.getDestination().getCityName());

                                        // SELECTED HOTEL DETAILS

                                        displayHotelDetails(
                                                trip,
                                                preferences.getDurationDays()
                                        );

                                        System.out.printf(
                                                "Transport Cost: Rs. %.2f%n",
                                                trip.getTransportCost());

                                        System.out.printf(
                                                "Accommodation Cost: Rs. %.2f%n",
                                                trip.getAccommodationCost());

                                        System.out.printf(
                                                "Food Cost: Rs. %.2f%n",
                                                trip.getFoodCost());

                                        System.out.printf(
                                                "Local Transport Cost: Rs. %.2f%n",
                                                trip.getLocalTransportCost());

                                        System.out.printf(
                                                "Attraction Cost: Rs. %.2f%n",
                                                trip.getAttractionCost());

                                        System.out.printf(
                                                "TOTAL ESTIMATED COST: Rs. %.2f%n",
                                                trip.getTotalCost());

                                        System.out.printf(
                                                "Estimated Travel Time: %.2f hours%n",
                                                trip.getEstimatedTravelHours());

                                        rank++;
                                    }

                                    // SELECT DESTINATION

                                    int choice = -1;

                                    while (choice < 1
                                            || choice > recommendations.size()) {

                                        System.out.println(
                                                "\n======================================");

                                        System.out.println(
                                                "       SELECT YOUR DESTINATION");

                                        System.out.println(
                                                "======================================");

                                        System.out.print(
                                                "Enter recommendation number (1 - "
                                                + recommendations.size() + "): ");

                                        try {

                                            choice = Integer.parseInt(
                                                    sc.nextLine().trim());

                                            if (choice < 1
                                                    || choice > recommendations.size()) {

                                                System.out.println(
                                                        "Invalid choice! Please try again.");
                                            }

                                        } catch (NumberFormatException e) {

                                            System.out.println(
                                                    "Please enter a valid number.");
                                        }
                                    }

                                    // SELECTED TRIP

                                    TripEstimate selectedTrip =
                                            recommendations.get(choice - 1);

                                    Destination selectedDestination =
                                            selectedTrip.getDestination();

                                    System.out.println("\n======================================");
                                    System.out.println("       YOUR SELECTED DESTINATION");
                                    System.out.println("======================================");

                                    System.out.println(
                                            selectedDestination.getCityName());

                                    // GENERATE ITINERARY

                                    System.out.println("\n======================================");
                                    System.out.println("       YOUR TRAVEL ITINERARY");
                                    System.out.println("======================================");

                                    ArrayList<ArrayList<Attraction>> dailyItinerary =
                                            generateItinerary(
                                                    selectedDestination,
                                                    attractions,
                                                    preferences.getDurationDays()
                                            );

                                    // FINAL TRIP SUMMARY

                                    System.out.println("\n======================================");
                                    System.out.println("       FINAL TRIP SUMMARY");
                                    System.out.println("======================================");

                                    System.out.println(
                                            "User: " + loggedInUser.getFullName());

                                    System.out.println(
                                            "Destination: "
                                            + selectedDestination.getCityName());

                                    System.out.println(
                                            "Duration: "
                                            + preferences.getDurationDays()
                                            + " days");

                                    // DISPLAY SELECTED HOTEL

                                    displayHotelDetails(
                                            selectedTrip,
                                            preferences.getDurationDays()
                                    );
                                    displayTransport(preferences, selectedTrip, routes);
                                    displayHospitals(selectedTrip.getSelectedHotel());

                                    System.out.printf(
                                            "Transport Cost: Rs. %.2f%n",
                                            selectedTrip.getTransportCost());

                                    System.out.printf(
                                            "Accommodation Cost: Rs. %.2f%n",
                                            selectedTrip.getAccommodationCost());

                                    System.out.printf(
                                            "Food Cost: Rs. %.2f%n",
                                            selectedTrip.getFoodCost());

                                    System.out.printf(
                                            "Local Transport Cost: Rs. %.2f%n",
                                            selectedTrip.getLocalTransportCost());

                                    System.out.printf(
                                            "Attraction Cost: Rs. %.2f%n",
                                            selectedTrip.getAttractionCost());

                                    System.out.printf(
                                            "TOTAL ESTIMATED COST: Rs. %.2f%n",
                                            selectedTrip.getTotalCost());

                                    System.out.printf(
                                            "Estimated Travel Time: %.2f hours%n",
                                            selectedTrip.getEstimatedTravelHours());

                                    // SAVE TRIP

                                    System.out.println("\n======================================");
                                    System.out.println("          SAVE YOUR TRIP?");
                                    System.out.println("======================================");

                                    System.out.println("1. Yes, save my trip");
                                    System.out.println("2. No, maybe later");

                                    System.out.print("Enter your choice: ");

                                    String saveChoice =
                                            sc.nextLine().trim();

                                    if (saveChoice.equals("1")) {

                                        tripService.saveTrip(
                                                sc,
                                                loggedInUser.getUserId(),
                                                preferences.getStartingCity(),
                                                preferences.getBudget(),
                                                preferences.getDurationDays(),
                                                selectedTrip,
                                                dailyItinerary
                                        );

                                    } else {

                                        System.out.println(
                                                "Your trip was not saved.");
                                    }
                                }

                            } finally {

                                connection.close();
                            }

                            System.out.println(
                                    "\nReturning to user menu...");

                            break;

                        default:

                            System.out.println(
                                    "Invalid choice! Please try again.");
                    }
                }
            }

        } catch (Exception e) {

            System.out.println("\nAn error occurred!");
            e.printStackTrace();

        } finally {

            sc.close();
        }
    }


    private static void adminMenu(Scanner sc) {
        dao.AdminDAO dao=new dao.AdminDAO(); String[] types={"DESTINATIONS","HOTELS","ATTRACTIONS","ROUTES"};
        while(true){System.out.println("ADMIN: 1 Add 2 View 3 Update 4 Deactivate 5 Hospitals 6 Logout");String c=sc.nextLine().trim();if(c.equals("6"))return;
            if(c.equals("5")){hospitalMenu(sc);continue;}
            try{System.out.println("Type: 1 Destinations 2 Hotels 3 Attractions 4 Routes");int n=Integer.parseInt(sc.nextLine().trim())-1;if(n<0||n>3)continue;String type=types[n];
                if(c.equals("2")){for(String row:dao.list(type))System.out.println(row);continue;}
                if(c.equals("4")){System.out.print("ID: ");dao.deactivate(type,Integer.parseInt(sc.nextLine().trim()));continue;}
                if(c.equals("3")){System.out.print("ID: ");int id=Integer.parseInt(sc.nextLine().trim());System.out.print("Allowed column: ");String col=sc.nextLine().trim();System.out.print("Value: ");dao.update(type,id,col,sc.nextLine());continue;}
                if(c.equals("1")){System.out.println("Enter comma-separated fields per schema (routes: from,to,mode,cost,hours; hotels: destination,name,type,price,url)");String[]v=sc.nextLine().split(",",-1);
                    if(type.equals("ROUTES")&&v.length==5)dao.add(type,v[0].trim(),v[1].trim(),v[2].trim(),Double.parseDouble(v[3].trim()),Double.parseDouble(v[4].trim()));
                    else if(type.equals("HOTELS")&&v.length==5){String u=v[4].trim();if(!u.isEmpty()&&!u.matches("https?://.+"))throw new IllegalArgumentException("Invalid URL");dao.add(type,Integer.parseInt(v[0].trim()),v[1].trim(),v[2].trim(),Double.parseDouble(v[3].trim()),u);}
                    else if(type.equals("ATTRACTIONS")&&v.length==6)dao.add(type,Integer.parseInt(v[0].trim()),v[1].trim(),v[2].trim(),Double.parseDouble(v[3].trim()),Double.parseDouble(v[4].trim()),v[5].trim());
                    else if(type.equals("DESTINATIONS")&&v.length==8)dao.add(type,v[0].trim(),v[1].trim(),v[2].trim(),v[3].trim(),v[4].trim(),Double.parseDouble(v[5].trim()),Double.parseDouble(v[6].trim()),Double.parseDouble(v[7].trim()));
                }
            }catch(Exception e){System.out.println("Admin operation failed: "+e.getMessage());}
        }
    }

    private static void hospitalMenu(Scanner sc){dao.HospitalDAO h=new dao.HospitalDAO();while(true){System.out.println("HOSPITALS: 1 Add (one hotel association) 2 View 3 Update hospital field 4 Set hotel distance 5 Deactivate 6 Back");String c=sc.nextLine().trim();if(c.equals("6"))return;try{if(c.equals("2")){for(String r:h.list())System.out.println(r);}else if(c.equals("5")){System.out.print("Hospital ID: ");h.deactivate(Integer.parseInt(sc.nextLine().trim()));}else if(c.equals("3")){System.out.print("ID: ");int id=Integer.parseInt(sc.nextLine().trim());System.out.print("Field: ");String f=sc.nextLine().trim();System.out.print("Value: ");h.update(id,f,sc.nextLine().trim());}else if(c.equals("4")){System.out.print("Hospital ID, hotel ID, distance km: ");String[]v=sc.nextLine().split(",");h.distance(Integer.parseInt(v[0].trim()),Integer.parseInt(v[1].trim()),Double.parseDouble(v[2].trim()));}else if(c.equals("1")){System.out.print("Name,destination ID,address,contact,website (blank allowed),emergency true/false/blank,hotel ID,distance km: ");String[]v=sc.nextLine().split(",",-1);if(v.length==8){String u=v[4].trim();if(!u.isEmpty()&&!u.matches("https?://.+"))throw new IllegalArgumentException("Invalid URL");Boolean e=v[5].trim().isEmpty()?null:Boolean.valueOf(v[5].trim());h.add(v[0].trim(),Integer.parseInt(v[1].trim()),v[2].trim(),v[3].trim(),u,e,Integer.parseInt(v[6].trim()),Double.parseDouble(v[7].trim()));}}}catch(Exception e){System.out.println("Hospital operation failed: "+e.getMessage());}}}

    // DISPLAY SELECTED HOTEL DETAILS

    private static void displayHotelDetails(
            TripEstimate trip,
            int durationDays) {

        Hotel hotel = trip.getSelectedHotel();

        System.out.println("\n---------- ACCOMMODATION ----------");

        if (hotel == null) {

            System.out.println(
                    "Hotel details are not available.");

            return;
        }

        int nights = durationDays - 1;

        System.out.println(
                "Hotel Name: " + hotel.getHotelName());

        System.out.println(
                "Accommodation Type: "
                + hotel.getAccommodationType());

        System.out.printf(
                "Price Per Night: Rs. %.2f%n",
                hotel.getEstimatedPricePerNight());

        System.out.println(
                "Number of Nights: " + nights);

        System.out.printf(
                "Total Hotel Cost: Rs. %.2f%n",
                trip.getAccommodationCost());
        System.out.println("Website: " + (hotel.getWebsiteUrl()==null || hotel.getWebsiteUrl().trim().isEmpty() ? "Website link not available" : hotel.getWebsiteUrl()));

        System.out.println(
                "----------------------------------");
    }

    private static void displayTransport(TripPreferences p,TripEstimate trip,ArrayList<TravelRoute> routes){String city=p.getStartingCity(),dest=trip.getDestination().getCityName();String preferred="BUDGET".equalsIgnoreCase(p.getAccommodationType())?"BUS":"TRAIN";TravelRoute chosen=null,alternative=null;for(TravelRoute r:routes){boolean match=(r.getFromLocation().equalsIgnoreCase(city)&&r.getToLocation().equalsIgnoreCase(dest))||(r.getFromLocation().equalsIgnoreCase(dest)&&r.getToLocation().equalsIgnoreCase(city));if(match){if(r.getTransportMode().equalsIgnoreCase(preferred)&&chosen==null)chosen=r;else if(alternative==null)alternative=r;}}System.out.println("\n---------- TRANSPORT SUGGESTION ----------");System.out.println("From "+city+" to "+dest);if(chosen==null)chosen=alternative;if(chosen==null){System.out.println("No matching route information is available. Existing trip estimate: Rs. "+String.format("%.2f",trip.getTransportCost()));return;}String mode=chosen.getTransportMode().toUpperCase();System.out.println("Suggested mode: "+mode+(mode.equalsIgnoreCase(preferred)?"":" (preferred mode unavailable; showing available alternative)"));System.out.println("Route: "+chosen.getFromLocation()+" → "+chosen.getToLocation());System.out.printf("Database route estimate: Rs. %.2f, %.2f hours%n",chosen.getEstimatedCost(),chosen.getEstimatedDurationHours());System.out.printf("Transport cost in trip estimate: Rs. %.2f%n",trip.getTransportCost());System.out.println("Check actual availability and booking: "+(mode.contains("TRAIN")?"https://www.irctc.co.in/":mode.contains("BUS")?"https://www.redbus.in/":"No matching booking site listed"));System.out.println("Database estimates are not live schedules or fares.");}
    private static void displayHospitals(Hotel hotel){System.out.println("\n---------- NEARBY HOSPITALS ----------");if(hotel==null){System.out.println("No nearby hospital information is currently available.");return;}try{java.util.List<model.NearbyHospital> hs=new dao.HospitalDAO().nearbyForHotel(hotel.getHotelId());if(hs.isEmpty()){System.out.println("No nearby hospital information is currently available.");return;}for(model.NearbyHospital h:hs){System.out.println(h.getName());System.out.println("  Distance: "+(h.getDistance()==null?"Not provided":h.getDistance()+" km"));System.out.println("  Address: "+h.getAddress());if(h.getContact()!=null)System.out.println("  Contact: "+h.getContact());if(h.getWebsite()!=null&&!h.getWebsite().isBlank())System.out.println("  Website: "+h.getWebsite());if(h.getEmergency()!=null)System.out.println("  Emergency services: "+(h.getEmergency()?"Available":"Not indicated as available"));}System.out.println("Administrator-maintained information; this may not be a complete local list.");}catch(Exception e){System.out.println("Hospital information unavailable; apply the hospital SQL migration and configure database access.");}}


    // GENERATE DAY-WISE ITINERARY

    private static ArrayList<ArrayList<Attraction>> generateItinerary(
            Destination destination,
            ArrayList<Attraction> attractions,
            int durationDays) {

        ArrayList<Attraction> selectedAttractions =
                new ArrayList<>();

        for (Attraction attraction : attractions) {

            if (attraction.getDestinationId()
                    == destination.getDestinationId()) {

                selectedAttractions.add(attraction);
            }
        }

        ArrayList<ArrayList<Attraction>> dailyItinerary =
                new ArrayList<>();

        double[] dailyHours = new double[durationDays];

        for (int i = 0; i < durationDays; i++) {

            dailyItinerary.add(new ArrayList<>());
        }

        if (selectedAttractions.isEmpty()) {

            System.out.println("No attractions available.");

            return dailyItinerary;
        }

        // DISTRIBUTE ATTRACTIONS ACROSS DAYS

        for (Attraction attraction : selectedAttractions) {

            double visitHours =
                    attraction.getEstimatedVisitHours();

            int selectedDay = -1;

            for (int day = 0; day < durationDays; day++) {

                if (dailyHours[day] + visitHours <= 6.0) {

                    if (selectedDay == -1
                            || dailyHours[day] < dailyHours[selectedDay]) {

                        selectedDay = day;
                    }
                }
            }

            if (selectedDay == -1) {

                selectedDay = 0;

                for (int day = 1; day < durationDays; day++) {

                    if (dailyHours[day] < dailyHours[selectedDay]) {

                        selectedDay = day;
                    }
                }
            }

            dailyItinerary.get(selectedDay).add(attraction);

            dailyHours[selectedDay] += visitHours;
        }

        // DISPLAY ITINERARY

        for (int day = 0; day < durationDays; day++) {

            System.out.println(
                    "\n--------------------------------------");

            System.out.println("DAY " + (day + 1));

            System.out.println(
                    "--------------------------------------");

            if (dailyItinerary.get(day).isEmpty()) {

                System.out.println(
                        "Free time! Explore the destination at your pace.");

                continue;
            }

            int placeNumber = 1;

            for (Attraction attraction :
                    dailyItinerary.get(day)) {

                System.out.println(
                        placeNumber + ". "
                        + attraction.getAttractionName());

                System.out.println(
                        "   Category: "
                        + attraction.getCategory());

                System.out.printf(
                        "   Visit Duration: %.2f hours%n",
                        attraction.getEstimatedVisitHours());

                System.out.printf(
                        "   Entry Fee: Rs. %.2f%n",
                        attraction.getEstimatedEntryFee());

                placeNumber++;
            }

            System.out.printf(
                    "\nTotal Sightseeing Time: %.2f hours%n",
                    dailyHours[day]);
        }

        return dailyItinerary;
    }
}
