package week2;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird can fly");
    }
}

class Animal1 {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Eagle extends Animal1 implements Flyable {
    public void fly() {
        System.out.println("Eagle is flying");
    }
}

public class ques4 {
    public static void main(String[] args) {

        Eagle e = new Eagle();

        e.eat();
        e.fly();
    }
}