/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class OndaklıSayıyıAyır {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("ondalıklı bir sayı gir:");
        double sayı = input.nextDouble();
        double mutlak = Math.abs(sayı);
        long tamKısım = (long) mutlak ;
        double ondalıkKısım = mutlak-tamKısım;
        
        if (sayı<0){
            tamKısım = -tamKısım;
        }
        System.out.println("Tam kısım :"+ tamKısım);
        System.out.printf("ondaklıklı kısım:%.10%n",ondalıkKısım);}
    }

    
    

    

