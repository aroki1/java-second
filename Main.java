import interfaces.*;
import java.util.ArrayList;
import java.util.Collections;
import models.*;

public class Main {

    public static void main(String[] args) {
        Employee employee1 = new Employee(
            "John",
            "Lennon",
            "Engineer",
            27045.78
        );
        Employee employee2 = new Employee(
            "George",
            "Harrison",
            "Mechanic",
            50000.00
        );
        Student student1 = new Student("Ringo", "Starr", 2.32);
        Student student2 = new Student("Paul", "McCartney", 3.89);

        ArrayList<Person> lst = new ArrayList<Person>();

        lst.add(0, student1);
        lst.add(1, employee1);
        lst.add(2, student2);
        lst.add(3, employee2);

        Collections.sort(lst);

        printData(lst);
    }

    public static void printData(Iterable<Person> lst) {
        for (Person person : lst) {
            System.out.printf(
                "%s earns %.2f tenge\n",
                person,
                person.getPaymentAmount()
            );
        }
    }
}
