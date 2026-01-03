package models;

public class Student extends Person {

    @Override
    public double getPaymentAmount() {
        if (this.gpa > 2.67) {
            return 36660.00;
        }
        return 0.00;
    }

    @Override
    public int compareTo(Person other) {
        if (this.getPaymentAmount() > other.getPaymentAmount()) {
            return 1;
        } else if (this.getPaymentAmount() < other.getPaymentAmount()) {
            return -1;
        } else {
            return 0;
        }
    }

    private Double gpa = 0.00;

    public Double getGpa() {
        return this.gpa;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }

    public Student() {
        super();
    }

    public Student(String name, String surname, Double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return (
            this.getPosition() +
            ": " +
            this.getId() +
            ". " +
            this.getName() +
            " " +
            this.getSurname()
        );
    }
}
