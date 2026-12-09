/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class SıcaklıkDonusum {
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.println("SICAKLIK DONUSUMU");
        System.out.println("1- Celsius -> Fahrenheit");
        System.out.println("2- Fahrenheit -> Celsius");
        System.out.println("3- Celsius -> Kelvin");
        System.out.println("4- Kelvin -> Celsius");
        System.out.println("5- Fahrenheit -> Kelvin");
        System.out.println("6- Kelvin -> Fahrenheit");
 
        System.out.print("Seciminizi giriniz: ");
        int secim = input.nextInt();
 
        System.out.print("Sicaklik degerini giriniz: ");
        double derece = input.nextDouble();
 
        double sonuc;
 
        switch (secim) {
 
            case 1:
                sonuc = (derece * 9 / 5) + 32;
                System.out.println(derece + " °C = " + sonuc + " °F");
                break;
 
            case 2:
                sonuc = (derece - 32) * 5 / 9;
                System.out.println(derece + " °F = " + sonuc + " °C");
                break;
 
            case 3:
                sonuc = derece + 273.15;
                System.out.println(derece + " °C = " + sonuc + " K");
                break;
 
            case 4:
                sonuc = derece - 273.15;
                System.out.println(derece + " K = " + sonuc + " °C");
                break;
 
            case 5:
                sonuc = (derece - 32) * 5 / 9 + 273.15;
                System.out.println(derece + " °F = " + sonuc + " K");
                break;
 
            case 6:
                sonuc = (derece - 273.15) * 9 / 5 + 32;
                System.out.println(derece + " K = " + sonuc + " °F");
                break;
 
            default:
                System.out.println("Hatali secim yaptiniz!");
        }
 
        input.close();
    }

}
