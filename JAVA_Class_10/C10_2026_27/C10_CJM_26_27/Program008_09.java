// Program to demonstrate the use of Salary of employees methods in a class

import java.util.*;

class Employee {
    String name;
    float basic;

    void getdata() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Employee's name:");
        name = in.nextLine();
        System.out.println("Enter Employee's basic salary:");
        basic = in.nextFloat();
    }
}

public class Main extends Employee {
    double da, hra, pf, gross, net;

    void calculate() {
        da = 50.0 / 100.0 * basic;
        hra = 10.0 / 100.0 * basic;
        pf = 8.33 / 100.0 * (basic + da);
        gross = basic + da + hra;
        net = gross - pf;
    }

    void display() {
        System.out.println("Employee's Name: " + name);
        System.out.println("Basic Salary: Rs " + basic);
        System.out.println("Dearness Allowance: Rs " + da);
        System.out.println("House Rent Allowance: Rs " + hra);
        System.out.println("Provident Fund: Rs " + pf);
        System.out.println("Gross Salary: Rs " + gross);
        System.out.println("Net Salary: Rs " + net);
    }

    public static void main(String[] args) {
        Main emp = new Main();
        emp.getdata();
        emp.calculate();
        emp.display();
    }
}

// o/p

// Enter Employee's name:
// SANCHARI
// Enter Employee's basic salary:
// 100000
// Employee's Name: SANCHARI
// Basic Salary: Rs 100000.0
// Dearness Allowance: Rs 50000.0
// House Rent Allowance: Rs 10000.0
// Provident Fund: Rs 12495.0
// Gross Salary: Rs 160000.0
// Net Salary: Rs 147505.0
