/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class İkiNoktadanGecenDogru {
    public static void main(String[]args){
        Scanner input = new Scanner (System.in);
        System.out.print("x1 y1 degerlerini gir :");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        System.out.print("x2 y2 degerlerini gir:");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();
        
        if(x1==x2 && y1==y2 ){
            System.out.println("iki nokta ayni; tek bir dogru belırlenemez.");
        }  else if (x1 ==x2){
            System.out.println("dikey dogru denklemi:x="+x1);
        }else {
            double m = (y2-y1)/(x2-x1);
            double b = y1-m*x1;
            System.out.printf("dogrunun egımı :%.4f*%n",m);
            System.out.printf("dogrunun denklemi:y=%.4f*x+%.4f%n",m,b);
            
                    
                    
        }
                    
        }
    }
    

