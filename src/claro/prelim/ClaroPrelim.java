package claro.prelim;

import java.util.Scanner;

public class ClaroPrelim {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter price of item: ");
        
        float priceOfItem = input.nextFloat();
        System.out.println("Enter quantity: ");
        
        int quantity = input.nextInt();
        
        float totalAmount = priceOfItem * quantity;
        System.out.printf("Total amount: %.2f%n", totalAmount);
    }
}

