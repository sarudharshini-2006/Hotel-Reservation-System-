import java.util.Scanner;

class pro{

    static int rooms[] = new int[5]; 

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelRoom(sc);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);
    }

    static void viewRooms() {
        System.out.println("\nRoom Status:");
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] == 0)
                System.out.println("Room " + (i + 1) + " is Available");
            else
                System.out.println("Room " + (i + 1) + " is Booked");
        }
    }

    static void bookRoom(Scanner sc) {
        System.out.print("Enter room number to book (1-5): ");
        int room = sc.nextInt();

        if (rooms[room - 1] == 0) {
            rooms[room - 1] = 1;
            System.out.println("Room booked successfully!");
        } else {
            System.out.println("Room already booked!");
        }
    }

    static void cancelRoom(Scanner sc) {
        System.out.print("Enter room number to cancel booking: ");
        int room = sc.nextInt();

        if (rooms[room - 1] == 1) {
            rooms[room - 1] = 0;
            System.out.println("Booking cancelled.");
        } else {
            System.out.println("Room was not booked.");
        }
    }
}

