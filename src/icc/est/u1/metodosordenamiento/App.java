/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package icc.est.u1.metodosordenamiento;

import Controller.PersonController;
import models.Person;

/**
 *
 * @author User
 */
public class App {


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Person[] personas = {
            new Person("juan",12,new int[] {10,15,20}),
            new Person("Ana",15,new int[]{15,15,20}),
            new Person("Carlos",10,new int[]{10,10,10}),
            new Person("Maria",52,new int[]{20,15,20}),
            new Person("Diego",122, new int[]{20,10,20}),
        };
        
        PersonController personController = new PersonController();

        System.out.println("ARREGLO SIN ORDENAR");
        personController.mostrarArreglo(personas);
        
        System.out.println("ARREGLO ORDENADO POR EDAD");
        personController.sortPersonByAge(personas);
        personController.mostrarArreglo(personas);
        
        System.out.println("ARREGLO ORDENADO POR NOTAS");
        personController.sortPersonByAvrNotas(personas);
        personController.mostrarArreglo(personas);
        
        System.out.println("ARREGLO ORDENADO POR VALOR DE NOMBRE");
        

        
        System.out.println("Depsues de sort por edad");
        personController.sortPersonByAge(personas);
        
        System.out.println("Despues de notas: ");
        personController.sortPersonByAvrNotas(personas);
        
        for(Person p: personas){
            System.out.println(p.getPromedio());
        }
        
    }
    
}
