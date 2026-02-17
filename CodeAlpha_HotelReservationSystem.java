import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }

    public String toString() {
        return roomNumber + "," + category + "," + price + "," + isBooked;
    }

    public static Room fromString(String data) {
        String[] parts = data.split(",");
        Room room = new Room(Integer.parseInt(parts[0]), parts[1], Double.parseDouble(parts[2]));
        room.isBooked = Boolean.parseBoolean(parts[3]);
        return room;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static final String FILE_NAME = "Rooms.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadRooms();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelBooking();
                case 4 -> {
                    saveRooms();
                    System.out.println("Thank You!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void loadRooms() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            rooms.add(new Room(101, "Standard", 1000));
            rooms.add(new Room(102, "Standard", 1000));
            rooms.add(new Room(201, "Deluxe", 2000));
            rooms.add(new Room(301, "Suite", 3000));
            saveRooms();
        } else {
            try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
                String line;
                while ((line = br.readLine()) != null) {
                    rooms.add(Room.fromString(line));
                }
            } catch (IOException e) {
                System.out.println("Error loading rooms!");
            }
        }
    }

    static void saveRooms() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Room r : rooms) {
                bw.write(r.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving rooms!");
        }
    }

    static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room: " + r.roomNumber +
                        " | Category: " + r.category +
                        " | Price: \u20B9" + r.price);
            }
        }
    }

    static void bookRoom() {
        viewRooms();
        System.out.print("Enter room number to book: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && !r.isBooked) {

                System.out.print("Enter Payment Amount: ");
                double payment = sc.nextDouble();

                if (payment >= r.price) {
                    r.isBooked = true;
                    saveRooms();
                    System.out.println("Room Booked Successfully!");
                } else {
                    System.out.println("Insufficient Payment!");
                }
                return;
            }
        }
        System.out.println("Room not available!");
    }

    static void cancelBooking() {
        System.out.print("Enter room number to cancel: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && r.isBooked) {
                r.isBooked = false;
                saveRooms();
                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }
        System.out.println("Invalid Room Number or Not Booked!");
    }
}
