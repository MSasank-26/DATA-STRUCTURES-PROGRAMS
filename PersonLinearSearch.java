/*
Question:
Write a program that takes the details of a person
(name, age, and city) and search for a specific name
using linear search.
*/

import java.util.Scanner;

class Person {

    String name;
    int age;
    String city;

    Person(String name, int age, String city) {

        this.name = name;
        this.age = age;
        this.city = city;
    }
}

public class PersonLinearSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();
        sc.nextLine();

        Person persons[] = new Person[n];

        // Input details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of person " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("City: ");
            String city = sc.nextLine();

            persons[i] = new Person(name, age, city);
        }

        // Search name
        System.out.print("\nEnter name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (persons[i].name.equalsIgnoreCase(searchName)) {

                System.out.println("\nPerson Found:");
                System.out.println("Name: " + persons[i].name);
                System.out.println("Age: " + persons[i].age);
                System.out.println("City: " + persons[i].city);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Person not found");
        }

        sc.close();
    }
}
