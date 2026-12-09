/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class HanoiKuleleri {
     public static void hanoi(int n, char kaynak, char yardimci, char hedef) {
 
        if (n == 1) {
            System.out.println(kaynak + " --> " + hedef);
            return;
        }
 
        hanoi(n - 1, kaynak, hedef, yardimci);
 
        System.out.println(kaynak + " --> " + hedef);
 
        hanoi(n - 1, yardimci, kaynak, hedef);
    }
 
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.print("Disk sayisini giriniz: ");
        int n = input.nextInt();
 
        System.out.println("\nTasima Adimlari:");
 
        hanoi(n, 'A', 'B', 'C');
 
        System.out.println("\nToplam Hamle Sayisi = "
                + ((int) Math.pow(2, n) - 1));
    }
}

    

