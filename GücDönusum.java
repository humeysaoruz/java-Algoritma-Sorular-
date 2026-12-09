/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class GücDönusum {
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.println("GUC BIRIMI DONUSUMU");
        System.out.println("1- Watt -> Kilowatt");
        System.out.println("2- Kilowatt -> Watt");
        System.out.println("3- Watt -> Beygir Gucu (HP)");
        System.out.println("4- Beygir Gucu (HP) -> Watt");
 
        System.out.print("Seciminizi giriniz: ");
        int secim = input.nextInt();
 
        System.out.print("Degeri giriniz: ");
        double deger = input.nextDouble();
 
        double sonuc;
 
        switch (secim) {
 
            case 1:
                sonuc = deger / 1000;
                System.out.println(deger + " W = " + sonuc + " kW");
                break;
 
            case 2:
                sonuc = deger * 1000;
                System.out.println(deger + " kW = " + sonuc + " W");
                break;
 
            case 3:
                sonuc = deger / 746;
                System.out.println(deger + " W = " + sonuc + " HP");
                break;
 
            case 4:
                sonuc = deger * 746;
                System.out.println(deger + " HP = " + sonuc + " W");
                break;
 
            default:
                System.out.println("Hatali secim yaptiniz!");
        }
 
        input.close();
    }
}

    

