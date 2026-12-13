package week2;

class Person {
    void displayInfo() {
        System.out.println("Person information");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Employee role");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Manager department");
    }
}

public class ques2 {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}