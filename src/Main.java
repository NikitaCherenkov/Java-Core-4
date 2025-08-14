import enums.Holiday;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
                new Employee("Иван", "Игоревич", "Овчинников", "8(495)000-11-22",
                        "Разработчик", 50000, 1985, 5, 15, Customer.Gender.MALE),
                new Employee("Андрей", "Викторович", "Безруков", "8(495)111-22-33",
                        "Монтажник", 52000, 1973, 10, 22, Customer.Gender.MALE),
                new Manager("Евгений", "Викторович", "Дельфинов", "8(495)222-33-44",
                        "Руководитель", 80000, 1970, 3, 8, Customer.Gender.MALE),
                new Employee("Наталья", "Павловна", "Иванова", "8(495)333-44-55",
                        "Старший разработчик", 90000, 1990, 7, 30, Customer.Gender.FEMALE)
        };

        Holiday todayHoliday = getTodayHoliday();

        congratulateEmployees(employees, todayHoliday);
    }

    private static Holiday getTodayHoliday() {
        LocalDate today = LocalDate.now();

        if (today.getMonthValue() == 1 && today.getDayOfMonth() == 1) {
            return Holiday.NEW_YEAR;
        } else if (today.getMonthValue() == 3 && today.getDayOfMonth() == 8) {
            return Holiday.WOMENS_DAY;
        } else if (today.getMonthValue() == 2 && today.getDayOfMonth() == 23) {
            return Holiday.MENS_DAY;
        } else {
            return Holiday.NONE;
        }
    }

    private static void congratulateEmployees(Employee[] employees, Holiday holiday) {
        System.out.println("Сегодня: " + holiday.getDescription());

        for (Employee emp : employees) {
            switch (holiday) {
                case NEW_YEAR:
                    System.out.printf("%s %s %s! %s!%n",
                            emp.getSurName(), emp.getName(), emp.getMidName(),
                            "С Новым Годом");
                    break;
                case WOMENS_DAY:
                    if (emp.getGender() == Customer.Gender.FEMALE) {
                        System.out.printf("%s %s %s! %s!%n",
                                emp.getSurName(), emp.getName(), emp.getMidName(),
                                "С международным женским днём");
                    }
                    break;
                case MENS_DAY:
                    if (emp.getGender() == Customer.Gender.MALE) {
                        System.out.printf("%s %s %s! %s!%n",
                                emp.getSurName(), emp.getName(), emp.getMidName(),
                                "С днём защитника Отечества");
                    }
                    break;
                default:
                    break;
            }
        }
    }
}