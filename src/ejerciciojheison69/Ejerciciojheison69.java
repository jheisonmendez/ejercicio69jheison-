/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciojheison69;
/**
 *
 * @author Administrador
 */
import java.util.Scanner;

public class Ejerciciojheison69 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el numero de escalones: ");
        int numero = sc.nextInt();

        dibujarEscalera(numero);
    }

    public static void dibujarEscalera(int n) {

        // escalera descendente (baja)
        if (n < 0) {
            for (int i = 0; i > n; i--) {
                for (int j = 0; j > i; j--) {
                    System.out.print(" ");
                }
                System.out.println("|_");
            }
        }

        // escalera ascendente (sube)
        if (n > 0) {
            for (int i = n; i >= 1; i--) {
                for (int j = 1; j < i; j++) {
                    System.out.print(" ");
                }
                System.out.println("_|");
            }
        }

        // número cero
        if (n == 0) {
            System.out.println("__");
        }
    }
}
