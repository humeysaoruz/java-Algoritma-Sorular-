/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class SilindirAlanHacim {
    public static void main(String[]args){
    Scanner input = new Scanner (System.in);
    System.out.print("yarıcap:");
    double r = input.nextDouble();
    System.out.print("yukseklık:");
    double h = input.nextDouble();
                                                                                                                                  
    if (r<=0|| h <=0 ){
        System.out.print("yarıcap ve yukseklık:");
        return;
    }
    double tabanAlanı = Math.PI*r*r;
    double yanalAlanı = 2*Math.PI*r*h;
    double toplamYuzeyAlanı = 2*tabanAlanı+yanalAlanı;
    double hacim =tabanAlanı*h;
    
    System.out.printf("toplam yuzey alanı:%.2f%n",toplamYuzeyAlanı);
    System.out.printf("hacim:%.2f%n",hacim);
    }
    
    
    
}
