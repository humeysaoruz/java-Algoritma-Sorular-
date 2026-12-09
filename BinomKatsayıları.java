/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */import java.math.BigInteger;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class BinomKatsayıları { // Faktöriyel metodu
    static BigInteger factorial(int sayi) {
        BigInteger sonuc = BigInteger.ONE;

        for (int i = 2; i <= sayi; i++) {
            sonuc = sonuc.multiply(BigInteger.valueOf(i));
        }

        return sonuc;
    }
    public static void main (String[]args){
        Scanner input = new Scanner (System.in);
        System.out.print("n degerini gir:");
        int n = input.nextInt();
        System.out.print("r degerini gır:");
        int r = input.nextInt();
        
        if (n<0 || r<0 || r>n){
            System.out.println("0<=r<=n olmali.");
            return;
        }
        //a)Faktorıyel yontemı 
        BigInteger faktoriyelYontemi=factorial(n).divide(factorial(r).multiply(factorial(n-r)));
        
        //b)CarpımYontemi 
        BigInteger carpımYontemi = BigInteger.ONE;
        for (int i= 1; i<=r; i++){
            carpımYontemi= carpımYontemi.multiply(BigInteger.valueOf(n-r+i)).divide(BigInteger.valueOf(i));
        }
        //c)Pascal yinelemesi
        BigInteger[][]pascal = new BigInteger[n+1][n+1];
        for (int i=0; i<=n; i++){
                pascal[i][0] = BigInteger.ONE;
                pascal[i][i] = BigInteger.ONE;
                for(int j =1 ; j<i ; j++){
                    pascal[i][j]= pascal[i-1][j-1].add(pascal[i-1][j]);
                }
                }
            System.out.println("faktoriyel yontemi:"+ faktoriyelYontemi);
            System.out.println("carpım yontemi:"+ carpımYontemi);
            System.out.println("yinelemeli yontem:"+ pascal[n][r]);
    }
    static BigInteger facrorial(int sayi){ 
        BigInteger sonuc = BigInteger.ONE;
        for(int i=2; i<=sayi; i++){
            sonuc = sonuc.multiply(BigInteger.valueOf(i));
        }
                    return sonuc;
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
        } 
                
                
                
                
                
                
                
    }

