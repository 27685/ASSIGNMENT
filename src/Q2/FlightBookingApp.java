package Q2;

import java.util.*;

class Entity {
    protected int id;
    protected Date createdDate;
    protected Date updatedDate;

    public Entity(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID must be greater than zero");
        this.id = id;
        this.createdDate = new Date();
        this.updatedDate = new Date();
    }
}

// ---------------- Airport ----------------
class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, String airportName, String code, String location) {
        super(id);
        if (!code.matches("[A-Z]{3}"))
            throw new IllegalArgumentException("Airport code must be 3 uppercase letters");
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }
}

// ---------------- Airline ----------------
class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, airportName, code, location);
        if (!airlineCode.matches("[A-Za-z]{2,4}"))
            throw new IllegalArgumentException("Airline code must be 2-4 letters");
        if (!contactEmail.contains("@"))
            throw new IllegalArgumentException("Invalid email");

        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }
}

// ---------------- Flight ----------------
class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, String airportName, String airportCode, String location,
                  String airlineName, String airlineCode, String email,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, airportName, airportCode, location, airlineName, airlineCode, email);

        if (baseFare <= 0)
            throw new IllegalArgumentException("Fare must be greater than 0");

        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    public double getBaseFare() { return baseFare; }
    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
}

// ---------------- Pilot ----------------
class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, String airportName, String airportCode, String location,
                 String airlineName, String airlineCode, String email,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {

        super(id, airportName, airportCode, location, airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare);

        if (experienceYears < 2)
            throw new IllegalArgumentException("Experience must be at least 2 years");

        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
    }
}

// ---------------- CabinCrew ----------------
class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift;

    public CabinCrew(int id, String airportName, String airportCode, String location,
                     String airlineName, String airlineCode, String email,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {

        super(id, airportName, airportCode, location, airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears);

        if (!shift.equalsIgnoreCase("Day") && !shift.equalsIgnoreCase("Night"))
            throw new IllegalArgumentException("Shift must be Day or Night");

        this.crewName = crewName;
        this.role = role;
        this.shift = shift;
    }
}

// ---------------- Passenger ----------------
class Passenger extends CabinCrew {
    protected String passengerName;
    protected int age;
    protected String gender;
    protected String contact;

    public Passenger(int id, String airportName, String airportCode, String location,
                     String airlineName, String airlineCode, String email,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {

        super(id, airportName, airportCode, location, airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift);

        if (age <= 0)
            throw new IllegalArgumentException("Age must be greater than 0");

        if (!gender.matches("(?i)Male|Female|Other"))
            throw new IllegalArgumentException("Gender must be Male, Female or Other");

        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
    }
}

// ---------------- Booking ----------------
class Booking extends Passenger {
    protected String bookingDate;
    protected String seatNumber;
    protected String travelClass;

    public Booking(int id, String airportName, String airportCode, String location,
                   String airlineName, String airlineCode, String email,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   String bookingDate, String seatNumber, String travelClass) {

        super(id, airportName, airportCode, location, airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact);

        if (!travelClass.matches("(?i)Economy|Business|First"))
            throw new IllegalArgumentException("Invalid travel class");

        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }

    public String getTravelClass() { return travelClass; }
}

// ---------------- Payment ----------------
class Payment extends Booking {
    protected String paymentDate;
    protected String paymentMethod;
    protected double amountPaid;

    public Payment(int id, String airportName, String airportCode, String location,
                   String airlineName, String airlineCode, String email,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   String bookingDate, String seatNumber, String travelClass,
                   String paymentDate, String paymentMethod, double amountPaid) {

        super(id, airportName, airportCode, location, airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass);

        if (amountPaid <= 0)
            throw new IllegalArgumentException("Payment must be greater than 0");

        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }

    public double getAmountPaid() { return amountPaid; }
}

// ---------------- Final Ticket Class ----------------
final class Ticket extends Payment {
    private String ticketNumber;
    private String issueDate;

    public Ticket(int id, String airportName, String airportCode, String location,
                  String airlineName, String airlineCode, String email,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  String bookingDate, String seatNumber, String travelClass,
                  String paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, String issueDate) {

        super(id, airportName, airportCode, location, airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);

        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public double calculateFare(double baseFare, String travelClass) {
        double taxes = baseFare * 0.15;       // 15% tax
        double discount = travelClass.equalsIgnoreCase("First") ? -50 :
                travelClass.equalsIgnoreCase("Business") ? -25 : 0;

        return baseFare + taxes + discount;
    }

    public void displayTicket(double finalFare) {
        System.out.println("27685" + "\n============== TICKET INFO ==============");
        System.out.println("27685" + "" + "Ticket Number       : " + ticketNumber);
        System.out.println("27685" + "Issued On           : " + issueDate);

        System.out.println("27685" + "\n-------------- FLIGHT INFO --------------");
        System.out.println("27685" + " " + "Flight Number       : " + getFlightNumber());
        System.out.println("27685" + " " + "Route               : " + getDeparture() + " → " + getDestination());
        System.out.println("27685" + " " + "Base Fare           : $" + getBaseFare());

        System.out.println("27685" + "\n-------------- PASSENGER INFO ------------");
        System.out.println("27685" + " " + "Passenger Name      : " + passengerName);
        System.out.println("27685" + " " + "Age                 : " + age);
        System.out.println("27685" + " " + "Gender              : " + gender);
        System.out.println("27685" + " " + "Contact             : " + contact);

        System.out.println("27685" + "\n-------------- BOOKING INFO --------------");
        System.out.println("27685" + " " + "Booking Date        : " + bookingDate);
        System.out.println("27685" + " " + "Seat Number         : " + seatNumber);
        System.out.println("27685" + " " + "Travel Class        : " + travelClass);

        System.out.println("27685" + "\n-------------- PAYMENT INFO --------------");
        System.out.println("27685" + " " + "Payment Date        : " + paymentDate);
        System.out.println("27685" + " " + "Payment Method      : " + paymentMethod);
        System.out.println("27685" + " " + "Amount Paid         : $" + getAmountPaid());

        System.out.println("27685" + "\n-------------- FINAL FARE ----------------");
        System.out.println("27685" + " " + "Total Fare          : $" + finalFare);
        System.out.println("27685" + "===========================================\n");
    }
}

// ================= MENU-DRIVEN APP =================
public class FlightBookingApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Ticket ticket = null;

        while (true) {
            System.out.println("27685" + "\n=============== FLIGHT BOOKING MENU ===============");
            System.out.println("27685" + " " + "1. Book a New Ticket");
            System.out.println("27685" + " " + "2. View Ticket");
            System.out.println("27685" + " " + "3. Exit");
            System.out.print("27685" + " " + "Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                try {
                    ticket = createTicket();
                    System.out.println("27685" + " " + "Ticket booked successfully!");
                } catch (Exception e) {
                    System.out.println("27685" + " " + "Error: " + e.getMessage());
                }

            } else if (ch == 2) {
                if (ticket == null) System.out.println("27685" + " " + "No ticket found!");
                else {
                    double finalFare = ticket.calculateFare(ticket.getBaseFare(), ticket.getTravelClass());
                    ticket.displayTicket(finalFare);
                }
            } else if (ch == 3) {
                System.out.println("27685" + " " + "Thank you!");
                break;
            } else System.out.println("27685" + " " + "Invalid input!");
        }
    }

    public static Ticket createTicket() {
        // Predefined system information
        int id = 1;
        String airportName = "Kigali International Airport";
        String airportCode = "KGL";
        String location = "Kigali";
        String airlineName = "RwandaAir";
        String airlineCode = "WB";
        String email = "info@rwandair.com";
        String flightNumber = "WB101";
        double baseFare = 500.0;
        String pilotName = "Captain Nkurunziza John";
        String licenseNumber = "PIL12345";
        int experienceYears = 10;
        String crewName = "Sarah Murekatete";
        String role = "Flight Attendant";
        String shift = "Day";

        // Flight Route Information
        System.out.println("\n--- Flight Route ---");
        System.out.print("Enter Departure City/Town: ");
        String departure = sc.nextLine();

        System.out.print("Enter Destination City/Town: ");
        String destination = sc.nextLine();

        // Passenger Information
        System.out.println("\n--- Passenger Information ---");
        System.out.print("Enter Passenger Name: ");
        String passengerName = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Gender (Male/Female/Other): ");
        String gender = sc.nextLine();

        // Phone number validation
        String contact = "";
        while (true) {
            System.out.print("Enter Contact (10 digits starting with 078, 079, 072, or 073): ");
            contact = sc.nextLine();
            if (contact.matches("^(078|079|072|073)\\d{7}$")) {
                break;
            } else {
                System.out.println("27685" + " " + "Invalid phone number! Must be 10 digits starting with 078, 079, 072, or 073.");
            }
        }

        // Booking Information
        System.out.println("\n--- Booking Information ---");
        System.out.print("Enter Booking Date (YYYY-MM-DD): ");
        String bookingDate = sc.nextLine();
        System.out.print("Enter Seat Number: ");
        String seatNumber = sc.nextLine();
        System.out.print("Enter Travel Class (Economy/Business/First): ");
        String travelClass = sc.nextLine();

        // Payment Information
        System.out.println("\n--- Payment Information ---");
        System.out.print("Enter Payment Date (YYYY-MM-DD): ");
        String paymentDate = sc.nextLine();
        System.out.print("Enter Payment Method: ");
        String paymentMethod = sc.nextLine();
        System.out.print("Enter Amount Paid: $");
        double amountPaid = sc.nextDouble(); sc.nextLine();

        // Ticket Information
        System.out.println("\n--- Ticket Information ---");
        System.out.print("Enter Ticket Number: ");
        String ticketNumber = sc.nextLine();
        System.out.print("Enter Issue Date (YYYY-MM-DD): ");
        String issueDate = sc.nextLine();

        return new Ticket(
                id, airportName, airportCode, location,
                airlineName, airlineCode, email,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid,
                ticketNumber, issueDate
        );
    }
}
