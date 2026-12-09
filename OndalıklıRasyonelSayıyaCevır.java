/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class OndalıklıRasyonelSayıyaCevır {
    public static  void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("ondalıklı sayıyı gır (ornek:3.5):");
        String giris = input.next().replace(',' , '.');
        try {
            BigDecimal sayı = new BigDecimal(giris).stripTrailingZeros();
        BigInteger pay = sayı.unscaledValue();
        int olcek = sayı.scale();
        BigInteger payda;
        if(olcek>=0){
            payda = BigInteger.TEN.pow(olcek);
        }else{
            pay = pay.multiply(BigInteger.TEN.pow(-olcek));
            payda = BigInteger.ONE;
        }
        BigInteger ebob = pay.abs().gcd(payda);
        pay = pay.divide(ebob);
        System.out.println("sade kesir:"+pay+"/"+payda );
    }catch (NumberFormatException e){
        System.out.println("gecerli bir ondalıklı sayı gıt .");
                
        }
    }
    
}

