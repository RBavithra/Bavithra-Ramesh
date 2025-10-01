package compositeapp.model;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String name;
    private String role;
    private int salary;
    private List<Employee> subordinates;

    public Employee(String name, String role, int salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
        subordinates = new ArrayList<>();
    }

    public void add(Employee e) {
        subordinates.add(e);
    }

    public void remove(Employee e) {
        subordinates.remove(e);
    }

    public List<Employee> getSubordinates() {
        return subordinates;
    }

    @Override
    public String toString() {
        return ("Employee :[ Name : " + name + ", Role : " + role + ", Salary : " + salary + " ]");
    }
}
