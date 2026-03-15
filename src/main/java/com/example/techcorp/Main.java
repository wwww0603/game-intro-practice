package com.example.techcorp;

public class Main {
    public static void main(String[] args) {
        // Create the company [cite: 105, 128]
        Company company = new Company("TechCorp", 50000);

        // Exercise 1: Add a third employee (Marek) [cite: 162]
        Employee anna = new Employee("Anna", 8, 7000);
        Employee piotr = new Employee("Piotr", 6, 6500);
        Employee marek = new Employee("Marek", 10, 8000); 

        company.hire(anna);
        company.hire(piotr);
        company.hire(marek);

        // Exercise 3: Increase the required work (e.g., to 100) [cite: 164]
        Project mobileApp = new Project("Mobile App", 100); 
        
        // Assign all three employees to the project [cite: 162]
        mobileApp.addEmployee(anna);
        mobileApp.addEmployee(piotr);
        mobileApp.addEmployee(marek);
        company.startProject(mobileApp);

        // Exercise 2: Create a second project [cite: 163]
        Project webPortal = new Project("Web Portal", 50);
        company.startProject(webPortal);

        // Exercise 4: Determine turns required to complete the project 
        int turns = 0;
        while (!mobileApp.isCompleted()) {
            mobileApp.workOneTurn(); // [cite: 88, 148]
            turns++;
            // Optional: Print progress of each turn
            System.out.println("Turn " + turns + ": Project progress increased.");
        }

        // Final Output
        System.out.println("--- Simulation Result ---");
        System.out.println("Project: " + mobileApp.getName() + " is completed!");
        System.out.println("Total turns required: " + turns);
    }
}