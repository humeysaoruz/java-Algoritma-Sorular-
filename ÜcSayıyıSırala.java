/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class ÜcSayıyıSırala {
    public static void main (String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("birinci sayıyı gir:");
        double a = input.nextDouble();
        System.out.print("ıkıncı sayıyı gir:");
        double b = input.nextDouble();
        System.out.print("ücüncu sayıyı gir:");
        double c = input.nextDouble();
        // degerleri buyukten kucuge sırala.
        double temp;
        if (a<b){
            temp=a;
            a=b;
            b = temp;
        }
        if (a<c);{
        temp = a ;
        a=c;
        c = temp;
    }
        if (b<c){
            temp = b ;
            b = c ;
            c = temp ;
        }
        System.out.println("buyukten kucuge :"+ a +">"+ b+ ">" + c);
    }
    
}
