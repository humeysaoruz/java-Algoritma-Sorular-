/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class HanelerToplamTek {
     public static void main(String[] args) {

        System.out.println("Haneler toplami tek olan sayilar:");

        for (int sayi = 1; sayi <= 99; sayi++) {

            int onlar = sayi / 10;
            int birler = sayi % 10;

            int toplam = onlar + birler;

            if (toplam % 2 == 1) {
                System.out.print(sayi + " ");
            }
        }
    }
}
    

