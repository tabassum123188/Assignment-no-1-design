package employees;

import interfaces.Employee;

public class Programmer implements Employee {
    @Override
    public void doWork() {
        System.out.println("Programmer is writing backend code.");
    }
}
