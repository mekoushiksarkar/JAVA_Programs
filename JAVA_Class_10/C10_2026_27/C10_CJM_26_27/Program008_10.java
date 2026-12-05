// Program to demonstrate the use of inheritance methods in a class

import java.util.*;

class Product {
    int pno;
    String name;
    int qnty;
    Scanner in = new Scanner(System.in);

    void getdata() {
        System.out.println("Enter Product number:");
        pno = in.nextInt();
        in.nextLine(); // Clears leftover newline buffer
        
        System.out.println("Enter Product name:");
        name = in.nextLine(); // Now supports spaces (e.g., "Wireless Mouse")
        
        System.out.println("Enter Quantity:");
        qnty = in.nextInt();
    }

    void show() {
        System.out.println("Product number: " + pno);
        System.out.println("Product name: " + name);
        System.out.println("Quantity: " + qnty);
    }
}

class Sale extends Product {
    double rate;
    double amount;
    // No need for a second Scanner; it inherits 'in' from Product

    void input() {
        System.out.println("Enter rate of the item purchased:");
        rate = in.nextDouble();
    }

    void calculate() {
        amount = rate * qnty;
    }

    void display() {
        System.out.println("Amount to be paid: " + amount);
    }
}

public class Main {
    public static void main(String[] args) {
        Sale s = new Sale();
        s.getdata();
        s.show();
        s.input();
        s.calculate();
        s.display();
    }
}


// o/p

// Enter Product number:
// 1234567890
// Enter Product name:
// CHIPS(PUFFCORN)
// Enter Quantity:
// 100
// Product number: 1234567890
// Product name: CHIPS(PUFFCORN)
// Quantity: 100
// Enter rate of the item purchased:
// 20
// Amount to be paid: 2000.0
