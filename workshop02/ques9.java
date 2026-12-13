package week2;

interface Runnable {
    void run();
}

class Car8 implements Runnable {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class ques9 {
    public static void main(String[] args) {
        Car8 c = new Car8();
        c.run();
    }
}