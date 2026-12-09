/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class ÜçgeninTürünüBelirleme {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.print("1.kenari girin:");
         double a = input.nextDouble();
         System.out.print("2.kenari girin:");
         double b = input.nextDouble();
         System.out.print("3.kenari girin:");
         double c = input.nextDouble();
         
         if(a<=0|| b<=0|| c<=0|| a+b <= c || a+c <= b || b+c <=a){
             System.out.println("gecerli nir ücgen degıl.");
         } else if (a==b && b==c ){
             System.out.println ("eskenar ucgen.");
         } else if ( a==b || a==c || b==c ){
             System.out.println("ikizkenar ucgen.");
         }else {
             System.out.println("cesıtkenar ucgen.");
         }
         
        
        
    }
    
}
