/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;




/**
 *
 * @author User
 */
public class YasHesaplama{
public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.print("Dogum gununuzu giriniz: ");
        int gun = input.nextInt();
 
        System.out.print("Dogum ayinizi giriniz: ");
        int ay = input.nextInt();
 
        System.out.print("Dogum yilinizi giriniz: ");
        int yil = input.nextInt();
 
        LocalDate dogumTarihi = LocalDate.of(yil, ay, gun);
        LocalDate bugun = LocalDate.now();
 
        // Yaş hesaplama
        Period yas = Period.between(dogumTarihi, bugun);
 
        // Geçen gün sayısı hesaplama
        long gunSayisi = ChronoUnit.DAYS.between(dogumTarihi, bugun);
 
        System.out.println("\nYasiniz: " + yas.getYears());
        System.out.println("Bugune kadar gecen gun sayisi: " + gunSayisi);
    }
}

    

