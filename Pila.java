/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * @author danie
 */
public class Pila {
    private nodoPila tope;
    private int tamano = 0;
    
    private void estaVacia() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
    }
    
   public void push(int valor) {
        nodoPila nuevo = new nodoPila(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamano++;
    }

    public int pop() {
        estaVacia();
        int valor = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;
        return valor;
    }

    public int peek() {
        estaVacia(); 
        return tope.getDato();
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public int tamanio() {
        return tamano;
    }

    
}
