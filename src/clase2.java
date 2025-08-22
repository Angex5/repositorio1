/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author angel
 */
import java.util.Scanner;
public class clase2 {
    public static void main(String[] args)
    {
    int n1,n2,n3,suma;
    Scanner lectura = new Scanner(System.in);
            
            System.out.println("ingresar numero 1 :");
            n1=lectura.nextInt();
                    
            System.out.println("ingresar numero 2 :");
            n2=lectura.nextInt();      
            
             System.out.println("ingresar numero 3 :");
            n3=lectura.nextInt();  
                    
    suma= n1 + n2 +n3 ;
        System.out.println("la suma es :" +suma);
    }
}
