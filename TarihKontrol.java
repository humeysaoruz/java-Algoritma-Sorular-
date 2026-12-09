/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class TarihKontrol{
        public static void main(String[]args){
{Scanner input = new Scanner(System.in);
 
        System.out.print("Gunu giriniz: ");
        int gun = input.nextInt();
 
        System.out.print("Ayi giriniz: ");
        int ay = input.nextInt();
 
        System.out.print("Yili giriniz: ");
        int yil = input.nextInt();
 
        boolean gecerli = true;
        int maxGun = 0;
 
        if (ay < 1 || ay > 12) {
            gecerli = false;
        } else {
 
            switch (ay) {
 
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    maxGun = 31;
                    break;
 
                case 4:
                case 6:
                case 9:
                case 11:
                    maxGun = 30;
                    break;
 
                case 2:
                    if ((yil % 400 == 0) || (yil % 4 == 0 && yil % 100 != 0))
                        maxGun = 29; // Artık yıl
                    else
                        maxGun = 28;
                    break;
            }
 
            if (gun < 1 || gun > maxGun) {
                gecerli = false;
            }
        }
 
        if (gecerli)
            System.out.println("Girilen tarih gecerlidir.");
        else
            System.out.println("Girilen tarih gecersizdir.");
 
        input.close();
        
    
}
        }
}
