public class Employee {
    private String name;
    private String midName;
    private String surName;
    private String position;
    private String phone;
    private int salary;
    private int birthYear;
    private int birthMonth;
    private int birthDay;
    private Customer.Gender gender;

    public Employee(String name, String midName, String surName,
                    String phone, String position, int salary,
                    int birthYear, int birthMonth, int birthDay, Customer.Gender gender) {
        this.name = name;
        this.midName = midName;
        this.surName = surName;
        this.position = position;
        this.phone = phone;
        this.salary = salary;
        this.birthYear = birthYear;
        this.birthMonth = birthMonth;
        this.birthDay = birthDay;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getMidName() {
        return midName;
    }

    public String getSurName() {
        return surName;
    }

    public String getPosition() {
        return position;
    }

    public String getPhone() {
        return phone;
    }

    public int getSalary() {
        return salary;
    }

    public int getAge() {
        return java.time.Year.now().getValue() - birthYear;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Customer.Gender getGender() {
        return gender;
    }

    public void setGender(Customer.Gender gender) {
        this.gender = gender;
    }

    public int compareDates(int yyyy1, int mm1, int dd1, int yyyy2, int mm2, int dd2) {
        int Date1 = yyyy1 * 10000 + mm1 * 100 + dd1;
        int Date2 = yyyy2 * 10000 + mm2 * 100 + dd2;

        return Date1 - Date2;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s, %s, зарплата: %d, возраст: %d",
                surName, name, midName, position, salary, getAge());
    }
}