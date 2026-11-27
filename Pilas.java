/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;
import java.util.Scanner;
/**
 *
 * @author danie
 */
public class Pilas {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Pila pila = new Pila();

        int opcion;

        do {
            System.out.println("\n===== MENÚ PILA =====");
            System.out.println("1. Apilar (push)");
            System.out.println("2. Desapilar (pop)");
            System.out.println("3. Ver tope (peek)");
            System.out.println("4. Verificar si está vacía");
            System.out.println("5. Ver tamaño");
            System.out.println("0. Salir");

            System.out.print("Opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Valor a apilar: ");
                    pila.push(teclado.nextInt());
                    System.out.println("Valor apilado correctamente");
                    break;

                case 2:
                    try {
                        int eliminado = pila.pop();
                        System.out.println("Elemento desapilado: " + eliminado);
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Tope de la pila: " + pila.peek());
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println(pila.isEmpty()
                            ? "La pila está vacía"
                            : "La pila tiene elementos");
                    break;

                case 5:
                    System.out.println("Tamaño: " + pila.tamanio());
                    break;

                case 0:
                    System.out.println("Hasta luego");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        teclado.close();
    }
}
