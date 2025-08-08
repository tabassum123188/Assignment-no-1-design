package employees;

import interfaces.Employee;

public class Artist implements Employee {
    @Override
    public void doWork() {
        System.out.println("Artist is creating visual assets.");
    }
}
