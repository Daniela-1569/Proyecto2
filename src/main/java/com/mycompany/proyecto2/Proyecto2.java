

package com.mycompany.proyecto2;

import io.reactivex.rxjava3.core.Observable;  
import java.util.Scanner;

/**
 *
 * @author PC01
 */
public class Proyecto2 {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     
        System.out.println("promedio de 3 notas");
        
        System.out.println("Ingrese el valor de num_1");
        int num1 = scanner.nextInt();
         System.out.println("Ingrese el valor de num_2");
        int num2 = scanner.nextInt();
         System.out.println("Ingrese el valor de num_3");
        int num3 = scanner.nextInt();
        
         //  PROGRAMACIÓN REACTIVA
        Observable.just(num1, num2, num3)
                .reduce(0, Integer::sum)  // Suma total
                .map(suma -> suma / 3.0)  // Promedio
                .subscribe(promedio -> {
                    System.out.println("El promedio es: " + promedio);
                });
    }
}