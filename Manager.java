package employees;

import interfaces.Employee;

public class Manager implements Employee {
    @Override
    public void doWork() {
        System.out.println("Manager is managing the team.");
    }
}
