/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author User
 */
public class Person {
    
    private String nombre;
    private int edad;
    private int[] notas;

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
        
    }

    public Person(String nombre, int edad, int[] notas) {
        this.nombre = nombre;
        this.edad = edad;
        this.notas = notas;
    }
    
    public Person() {
    }
    @Override
    public String toString() {
        return "Person [nombre=" + nombre + ", edad=" + edad + "]";
    }
    
    public double getPromedio(){
        double suma=0;
        for(int i: notas){
            suma += notas[i];
        }
        return suma/notas.length;
    }
}
