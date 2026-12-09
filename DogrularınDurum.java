/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author User
 */
public class DogrularınDurum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("1. Dogru (y = m1x + n1)");
        System.out.print("m1 = ");
        double m1 = input.nextDouble();

        System.out.print("n1 = ");
        double n1 = input.nextDouble();

        System.out.println("\n2. Dogru (y = m2x + n2)");
        System.out.print("m2 = ");
        double m2 = input.nextDouble();

        System.out.print("n2 = ");
        double n2 = input.nextDouble();

        if (m1 == m2) {
            System.out.println("Dogrular birbirine paraleldir.");
        }
        else if (m1 * m2 == -1) {
            System.out.println("Dogrular birbirine diktir.");
        }
        else {
            System.out.println("Dogrular birbirini keser.");
        }

        input.close();
    }
}
    

