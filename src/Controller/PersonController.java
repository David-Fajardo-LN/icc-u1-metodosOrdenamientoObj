/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import models.Person;
/**
 *
 * @author User
 */
public class PersonController {
    
    public void mostrarArreglo(Person[] personas){
        for(Person p : personas){
            System.out.println(p);
        }
    }
    
    public void sortPersonByAge(Person[] personas){
        for(int i=1; i<personas.length;i++){
            Person aux = personas[i];
            int j = i-1;
        
            while(j  >= 0  && (personas[j].getEdad()) > aux.getEdad()){
                personas[j+1]=personas[j];
                j--;
            }
            personas[j+1]=aux;
        }
    }
    
    public void sortPersonByAvrNotas(Person[] personas){
        for(int i=1; i<personas.length; i++){
            int index = 1;
            for(int j=i+1; j<personas.length; j++){
                if(personas[j].getPromedio()<personas[index].getPromedio()){
                    index = j;
                }
            }
            Person temp=personas[index];
            personas[index]=personas[i];
            personas[i]=temp;
        }
    }
    
    //Vocales valen5
    //consonantes valen el valor de la edad
    //Juan : 20 +5+5+20 = 50
    public int getNombreValue(String nombre){        
        int suma= 0; 
        for(int i=0; i<nombre.length(); i++){
            char letra = nombre.charAt(i);
            if(letra =='a' || letra =='e'|| letra=='i' || letra =='o' || letra=='u'){
                suma+=5;
            }else{
                suma +=20;
            }
        }
        return suma;
    }
}
