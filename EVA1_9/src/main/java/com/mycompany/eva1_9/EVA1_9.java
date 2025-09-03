/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_9;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_9 {

    public static void main(String[] args) {
        String nombre;
        int edad;
        double promedio;
         System.out.println("Introduce el nombre completo:");
         Scanner Input = new Scanner (System.in);
         nombre = Input.nextLine();
          System.out.println("El nombre capturado es:");
           System.out.println(nombre);
            System.out.println("Introduce la edad:");
            Input.nextInt();
              System.out.println("Captura el promedio:");
              Input.nextDouble();
        
    }
}
