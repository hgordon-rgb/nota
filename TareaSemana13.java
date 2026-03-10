/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg13;

import java.util.Scanner;

public class TareaSemana13 {

    public static double calcularPromedio(double n1, double n2, double n3, double n4) {
        double promedio = (n1 + n2 + n3 + n4) / 4;
        return promedio;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la primera nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Ingresa la segunda nota: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Ingresa la tercera nota: ");
        double nota3 = scanner.nextDouble();

        System.out.print("Ingresa la cuarta nota: ");
        double nota4 = scanner.nextDouble();

        double promedio = calcularPromedio(nota1, nota2, nota3, nota4);

        System.out.println("El promedio de las cuatro notas es: " + promedio);

        scanner.close();

    }

}
