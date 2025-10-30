package codeAlpha;

import java.util.*;
import java.time.LocalDate;

// Room class — represents a hotel room
class Room {
    private int roomNumber;
    private String category; // Standard, Deluxe, Suite
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomNumber, String category, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Room No: " + roomNumber + " | Type: " + category +
               " | Price: ₹" + pricePerNight + " | Available: " + isAvailable;
    }
}

// Reservation class — represents a booking
class Reservation {
    private int reservationId;
    private String customerName;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;

    public Reservation(int reservationId, String customerName, Room room,
                       LocalDate checkInDate, LocalDate checkOutDate, double totalAmount) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = totalAmount;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Room getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "\nReservation ID: " + reservationId +
               "\nCustomer: " + customerName +
               "\nRoom: " + room.getRoomNumber() + " (" + room.getCategory() + ")" +
               "\nCheck-in: " + checkInDate +
               "\nCheck-out: " + checkOutDate +
               "\nTotal Amount: ₹" + totalAmount +
               "\n----------------------------";
    }
}

// Hotel class — manages rooms and reservations
class Hotel {
    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();
    private int nextReservationId = 1;

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void showAvailableRooms() {
        System.out.println("\nAvailable Rooms:");
        boolean found = false;
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No rooms available right now.");
        }
    }

    public void bookRoom(String customerName, int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && r.isAvailable()) {
                double total = r.getPricePerNight() * (checkOut.toEpochDay() - checkIn.toEpochDay());
                Reservation res = new Reservation(nextReservationId++, customerName, r, checkIn, checkOut, total);
                reservations.add(res);
                r.setAvailable(false);
                System.out.println("\nProcessing payment...");
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
                System.out.println("✅ Payment successful!");
                System.out.println("✅ Booking successful! Reservation ID: " + res.getReservationId());
                return;
            }
        }
        System.out.println("❌ Room not available or invalid room number!");
    }

    public void cancelReservation(int reservationId) {
        for (Reservation res : reservations) {
            if (res.getReservationId() == reservationId) {
                res.getRoom().setAvailable(true);
                reservations.remove(res);
                System.out.println("✅ Reservation cancelled successfully.");
                return;
            }
        }
        System.out.println("❌ Reservation ID not found!");
    }

    public void viewBookings() {
        if (reservations.isEmpty()) {
            System.out.println("\nNo reservations found.");
        } else {
            System.out.println("\nAll Reservations:");
            for (Reservation res : reservations) {
                System.out.println(res);
            }
        }
    }
}

// Main class — entry point
public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        // Adding some sample rooms
        hotel.addRoom(new Room(101, "Standard", 2000));
        hotel.addRoom(new Room(102, "Deluxe", 3500));
        hotel.addRoom(new Room(103, "Suite", 5000));

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> hotel.showAvailableRooms();

                case 2 -> {
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int roomNo = sc.nextInt();
                    System.out.print("Enter check-in date (YYYY-MM-DD): ");
                    LocalDate checkIn = LocalDate.parse(sc.next());
                    System.out.print("Enter check-out date (YYYY-MM-DD): ");
                    LocalDate checkOut = LocalDate.parse(sc.next());
                    hotel.bookRoom(name, roomNo, checkIn, checkOut);
                }

                case 3 -> {
                    System.out.print("Enter Reservation ID to cancel: ");
                    int id = sc.nextInt();
                    hotel.cancelReservation(id);
                }

                case 4 -> hotel.viewBookings();

                case 5 -> {
                    System.out.println("Thank you for using Hotel Reservation System!");
                    sc.close();
                    return;
                }

                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
}

