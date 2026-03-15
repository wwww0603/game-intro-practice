package com.example.techcorp;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private String name;
    private int requiredWork;
    private int progress = 0;
    private List<Employee> team = new ArrayList<>();

    public Project(String name, int requiredWork) {
        this.name = name;
        this.requiredWork = requiredWork;
    }

    public void addEmployee(Employee employee) {
        team.add(employee);
    }

    public void workOneTurn() {
        for (Employee e : team) {
            progress += e.work(); // Every employee contributes work [cite: 101]
        }
        if (progress > requiredWork) progress = requiredWork;
    }

    public boolean isCompleted() {
        return progress >= requiredWork;
    }

    public String getName() { return name; }
}