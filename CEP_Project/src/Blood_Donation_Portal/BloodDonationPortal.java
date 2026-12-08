package Blood_Donation_Portal;

import java.util.ArrayList;
import java.util.Scanner;

class Donor {
    String name;
    int age;
    String bloodGroup;
    String city;

    Donor(String name, int age, String bloodGroup, String city) {
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.city = city;
    }
}

public class BloodDonationPortal {

    static ArrayList<Donor> donorList = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n==== Blood Donation Portal ====");
            System.out.println("1. Add Donor");
            System.out.println("2. View Donors");
            System.out.println("3. Search by Blood Group");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addDonor(sc);
                    break;

                case 2:
                    viewDonors();
                    break;

                case 3:
                    searchDonor(sc);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ✅ Updated Method with Age Check
    static void addDonor(Scanner sc) {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        // Age Eligibility Check
        if (age < 18) {
            System.out.println("Not eligible to donate blood (Age must be 18 or above).");
            return;   // stop here, do not add donor
        }

        System.out.print("Enter Blood Group: ");
        String bloodGroup = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        Donor donor = new Donor(name, age, bloodGroup, city);
        donorList.add(donor);

        System.out.println("Donor added successfully!");
    }

    static void viewDonors() {

        if (donorList.isEmpty()) {
            System.out.println("No donors available.");
            return;
        }

        System.out.println("\n--- Donor List ---");

        for (Donor d : donorList) {
            System.out.println("Name: " + d.name +
                    " | Age: " + d.age +
                    " | Blood Group: " + d.bloodGroup +
                    " | City: " + d.city);
        }
    }

    static void searchDonor(Scanner sc) {

        System.out.print("Enter Blood Group to Search: ");
        String bg = sc.nextLine();

        boolean found = false;

        for (Donor d : donorList) {
            if (d.bloodGroup.equalsIgnoreCase(bg)) {
                System.out.println("Name: " + d.name +
                        " | City: " + d.city);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No donor found with this blood group.");
        }
    }
}