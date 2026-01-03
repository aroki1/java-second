package models;

public class Employee extends Person {

    @Override
    public double getPaymentAmount() {
        return this.salary;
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

    private String position = "Employee";
    private Double salary = 0.00;

    public void setPosition(String position) {
        this.position = position;
    }

    public Double getSalary() {
        return this.salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Employee() {
        super();
    }

    public Employee(
        String name,
        String surname,
        String position,
        Double salary
    ) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public String getPosition() {
        return this.position;
    }

    @Override
    public String toString() {
        return (
            "Employee" +
            ": " +
            this.getId() +
            ". " +
            this.getName() +
            " " +
            this.getSurname()
        );
    }
}
