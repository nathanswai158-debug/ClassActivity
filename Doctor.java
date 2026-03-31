package ClassActivity;

import java.util.Scanner;

class Doctor extends Person implements Payable{
    private String specialization;
    private double salary;

    Scanner input = new Scanner(System.in);
    System.out.print("Enter Doctor Name: ");
    String name = input.nextLine();
    }