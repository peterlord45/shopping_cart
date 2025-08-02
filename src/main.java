/*
This program will ask the user to input an item, the price of item, and quantity of item.
From there the program will calculate the total by multiplying the price and quantity.
It will then output the total price.

EXPECTED OUTPUT:
What item would you like to buy?: "item"
What is the price for each: 'price num'
How many would you like?: 'num'

You have bought 'num' "item"
Your total is '$'"price num * num"
*/
import java.util.Scanner;

public class main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();

        System.out.print("What is the price for each: ");
        price = scanner.nextDouble();

        System.out.print("How many would you like?: ");
        quantity = scanner.nextInt();

        total = price * quantity;
        System.out.println("\nYou have bought " + quantity + " " + item +"/s" );
        System.out.println("Your total is " + currency + total );


        scanner.close();
    }
}
