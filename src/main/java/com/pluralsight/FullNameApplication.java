package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        //use information
        String firstName;
        String middleName;
        String lastName;
        String suffix;

        //output
        String fullName;

        System.out.print("Enter first name: ");
        firstName = scanner.nextLine().trim();
        fullName = firstName;

        System.out.print("Enter middle name: ");
        middleName = scanner.nextLine().trim();
        if (!middleName.isEmpty()) {
            fullName += " " + middleName + " ";
        } else {
            fullName += " ";
        }

        System.out.print("Enter last name: ");
        lastName = scanner.nextLine().trim();
        fullName += lastName;

        System.out.print("Enter suffix: ");
        suffix = scanner.nextLine().trim();
        if (!suffix.isEmpty()){
            fullName += ", " + suffix;
        }

        System.out.println();
        System.out.printf("Full name: %s", fullName);
    }
}
