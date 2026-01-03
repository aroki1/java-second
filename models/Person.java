package models;

import interfaces.Payable;

public abstract class Person implements Payable, Comparable<Person> {

    @Override
    public abstract double getPaymentAmount();

    @Override
    public abstract int compareTo(Person other);

    private static int idCounter = 1;

    private int id;
    private String name = "Name";
    private String surname = "Surname";

    public int getId() {
        return this.id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getSurname() {
        return this.surname;
    }

    public Person() {
        this.id = idCounter++;
    }

    public Person(String name, String surname) {
        this.id = idCounter++;
        this.name = name;
        this.surname = surname;
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }

    public String getPosition() {
        return "Student";
    }
}
