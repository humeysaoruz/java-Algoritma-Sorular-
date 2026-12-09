/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class HanelerToplamı {
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.print("Bir tam sayi giriniz: ");
        int sayi = input.nextInt();
 
        int toplam = 0;
        sayi = Math.abs(sayi); // Negatif sayılar için
 
        while (sayi > 0) {
            toplam = toplam + (sayi % 10);
            sayi = sayi / 10;
        }
 
        System.out.println("Haneler Toplami = " + toplam);
 
        input.close();
    }
}
    

