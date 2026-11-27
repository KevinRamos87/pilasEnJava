/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * @author danie
 */
public class nodoPila {
    private int dato;          // valor almacenado en el nodo
    private nodoPila siguiente;     // referencia al siguiente nodo (null si es el último)

    // Constructores
    public nodoPila(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
    public nodoPila(int x, nodoPila sig){
        this.dato = x;
        this.siguiente = sig;
    }
    
    // Getters y Setters
    public void setDato(int x){
        this.dato = x;
    }
    
    public int getDato(){
        return dato;
    }
    
    public void setSiguiente(nodoPila sig){
        this.siguiente = sig;
    }
    
    public nodoPila getSiguiente(){
        return siguiente;
    }

}
