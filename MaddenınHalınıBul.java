/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class MaddenınHalınıBul {
    public static void main(String[]args){
        Scanner input = new Scanner (System.in);
        System.out.print("Maddenin sıcaklıgını celsius olara girin:");
        double sicaklik = input.nextDouble();
        // bu örnekte suyun donma ve kaynama noktaları kullanılmıstır.
        if (sicaklik <=0){ 
            System.out.println("katı( buz)");
        } else if ( sicaklik <100){
            System.out.println("sıvı(su)");
        } else{
            System.out.println("gaz(su buhar)");
        }
    }
    
}
