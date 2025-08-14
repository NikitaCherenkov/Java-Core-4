public class Manager extends Employee {
    public Manager(String name, String midName, String surName,
                   String phone, String position, int salary,
                   int birthYear, int birthMonth, int birthDay, Customer.Gender gender) {
        super(name, midName, surName, phone, position, salary, birthYear, birthMonth, birthDay, gender);
    }

    public static void increaseSalary(Employee[] employees, int increment) {
        for (Employee emp : employees) {
            if (!(emp instanceof Manager)) {
                emp.setSalary(emp.getSalary() + increment);
            }
        }
    }
}