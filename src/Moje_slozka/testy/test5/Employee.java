package Moje_slozka.testy.test5;

import java.util.Objects;
import java.util.Queue;

public class Employee {
    public String name;
    public int freeTime;
    public int totalReward;

    public Employee(String name, int freeTime) {
        this.name = name;
        this.freeTime = freeTime;
        this.totalReward = 0;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", freeTime=" + freeTime +
                '}';
    }

    public void doTask(Queue<Employee> employees, Queue<Task> tasks, int reward) {

        Task task = tasks.poll();

        assert task != null;
        if (this.freeTime >= task.comleteTime) {
            this.freeTime -= task.comleteTime;
            this.totalReward += reward;
            employees.add(this);
        }
        else {
            System.out.println(this.totalReward);
            tasks.add(task);
        }
    }


}
