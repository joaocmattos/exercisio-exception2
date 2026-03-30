import models.entities.Workshop;
import models.exceptions.WorkshopException;

import java.util.Locale;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter workshop data");
        System.out.println("Title: ");
        String title = sc.nextLine();
        System.out.println("Available seats: ");
        int availableSeats = sc.nextInt();
        System.out.println("Max seats per person: ");
        int maxSeatsPerPearson = sc.nextInt();
        Workshop workshop = new Workshop(title, availableSeats,maxSeatsPerPearson);

        System.out.println("Enter amount for registration: ");
        int amount = sc.nextInt();

        try {
            workshop.register(amount);
            System.out.println("New available seats: " + workshop.getAvailableSeats());
        }
        catch (WorkshopException e) {
            System.out.println(e.getMessage());
        }










        sc.close();
    }
}