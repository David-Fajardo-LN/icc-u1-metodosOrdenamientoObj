import controllers.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("juan",12),
            new Person("Pepe",15),
            new Person("Luis",10),
            new Person("Ana",52),
            new Person("Carlos",122),
            new Person("Choclo",2),
            new Person("Don bosquito",545)
        };

        for(Person person : personas){
            System.out.println(person);
        }

        PersonController personController = new PersonController();
        personController.sortPersonByAge(personas);
        


    }
}
