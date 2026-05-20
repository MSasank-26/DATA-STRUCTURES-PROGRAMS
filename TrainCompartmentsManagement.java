/*
Question:
A train is travelling from New Delhi to Trivandrum.
Initially it started with 20 compartments.
At Bhopal delinked 9 and 12 compartments.
At Nagpur link some more compartments at the end of train.
Each compartment contains 60 members.
Store 60 member details for each compartment.
*/

import java.util.ArrayList;

class Member {
    int memberId;

    Member(int memberId) {
        this.memberId = memberId;
    }
}

class Compartment {
    int compartmentNo;
    ArrayList<Member> members = new ArrayList<>();

    Compartment(int compartmentNo) {
        this.compartmentNo = compartmentNo;

        // Add 60 members
        for (int i = 1; i <= 60; i++) {
            members.add(new Member(i));
        }
    }
}

public class TrainCompartmentsManagement {

    ArrayList<Compartment> train = new ArrayList<>();

    // Add compartment
    void addCompartment(int no) {
        train.add(new Compartment(no));
    }

    // Remove compartment
    void removeCompartment(int no) {

        train.removeIf(c -> c.compartmentNo == no);
    }

    // Display compartments
    void displayTrain() {

        System.out.println("Train Compartments:");

        for (Compartment c : train) {
            System.out.println("Compartment No: " + c.compartmentNo +
                    " | Members: " + c.members.size());
        }
    }

    public static void main(String[] args) {

        TrainCompartmentsManagement t = new TrainCompartmentsManagement();

        // Initially 20 compartments
        for (int i = 1; i <= 20; i++) {
            t.addCompartment(i);
        }

        // Remove 9 and 12 at Bhopal
        t.removeCompartment(9);
        t.removeCompartment(12);

        // Add new compartments at Nagpur
        t.addCompartment(21);
        t.addCompartment(22);

        t.displayTrain();
    }
}
