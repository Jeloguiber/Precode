/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package newapp;
import java.util.Scanner;
/**
 *
 * @author Lenovo
 */
public class NewApp {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter principal amount: ");
        float prin = sc.nextFloat();
        
        System.out.println("enter annual interest rate(%): ");
        float air = sc.nextFloat();

        
       float totl = prin * (air / 100f);
        System.out.printf("Interest for one year: %.2f%n", totl);
    }
    
}
