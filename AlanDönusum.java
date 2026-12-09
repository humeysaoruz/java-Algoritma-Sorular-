/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class AlanDönusum {
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.println("Alan Donusum Programi");
        System.out.println("1- Metrekare (m²) -> Santimetrekare (cm²)");
        System.out.println("2- Metrekare (m²) -> Kilometrekare (km²)");
        System.out.println("3- Metrekare (m²) -> Hektar (ha)");
 
        System.out.print("Seciminiz: ");
        int secim = input.nextInt();
 
        System.out.print("Alan degerini giriniz: ");
        double alan = input.nextDouble();
 
        switch (secim) {
 
            case 1:
                System.out.println("Sonuc = " + (alan * 10000) + " cm²");
                break;
 
            case 2:
                System.out.println("Sonuc = " + (alan / 1000000) + " km²");
                break;
 
            case 3:
                System.out.println("Sonuc = " + (alan / 10000) + " ha");
                break;
 
            default:
                System.out.println("Gecersiz secim!");
        }
 
        input.close();
    }
}


