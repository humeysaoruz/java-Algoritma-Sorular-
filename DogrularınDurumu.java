/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class DogrularınDurumu {
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.println("Devre Elemani Seciniz:");
        System.out.println("1- Direnc");
        System.out.println("2- Bobin");
        System.out.println("3- Kondansator");
        System.out.print("Seciminiz: ");
        int secim = input.nextInt();
 
        System.out.print("Eleman sayisini giriniz: ");
        int n = input.nextInt();
 
        double[] dizi = new double[n];
 
        for (int i = 0; i < n; i++) {
            System.out.print((i + 1) + ". eleman degerini giriniz: ");
            dizi[i] = input.nextDouble();
        }
 
        double seri = 0;
        double paralel = 0;
 
        switch (secim) {
 
            case 1: // Direnç
 
                // Seri
                for (int i = 0; i < n; i++) {
                    seri += dizi[i];
                }
 
                // Paralel
                double toplam1 = 0;
                for (int i = 0; i < n; i++) {
                    toplam1 += 1.0 / dizi[i];
                }
                paralel = 1.0 / toplam1;
 
                System.out.println("\nDirenc Sonuclari");
                System.out.println("Seri Esdeger Direnc = " + seri + " Ohm");
                System.out.println("Paralel Esdeger Direnc = " + paralel + " Ohm");
                break;
 
            case 2: // Bobin
 
                // Seri
                for (int i = 0; i < n; i++) {
                    seri += dizi[i];
                }
 
                // Paralel
                double toplam2 = 0;
                for (int i = 0; i < n; i++) {
                    toplam2 += 1.0 / dizi[i];
                }
                paralel = 1.0 / toplam2;
 
                System.out.println("\nBobin Sonuclari");
                System.out.println("Seri Esdeger Bobin = " + seri + " H");
                System.out.println("Paralel Esdeger Bobin = " + paralel + " H");
                break;
 
            case 3: // Kondansator
 
                // Seri
                double toplam3 = 0;
                for (int i = 0; i < n; i++) {
                    toplam3 += 1.0 / dizi[i];
                }
                seri = 1.0 / toplam3;
 
                // Paralel
                for (int i = 0; i < n; i++) {
                    paralel += dizi[i];
                }
 
                System.out.println("\nKondansator Sonuclari");
                System.out.println("Seri Esdeger Kondansator = " + seri + " F");
                System.out.println("Paralel Esdeger Kondansator = " + paralel + " F");
                break;
 
            default:
                System.out.println("Gecersiz secim!");
        }
 
        input.close();
    }

}
