/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class ÜstelFaktörıyel {
    public static long ustelFaktoriyel(int n) {
 
        if (n == 1)
            return 1;
 
        return (long) Math.pow(n, ustelFaktoriyel(n - 1));
    }
 
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.print("Kucuk pozitif bir tamsayi giriniz: ");
        int n = input.nextInt();
 
        long sonuc = ustelFaktoriyel(n);
 
        System.out.println(n + " sayisinin ustel faktoriyeli = " + sonuc);
 
        input.close();
    }
}

