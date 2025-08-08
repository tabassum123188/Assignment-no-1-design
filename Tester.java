package employees;

import interfaces.Employee;

public class Tester implements Employee {
    @Override
    public void doWork() {
        System.out.println("Tester is testing the product.");
    }
}
