package org.example.model;

public class User {
    private String name;
    private FitnessGoal fitnessGoal;

    public User(String name, FitnessGoal fitnessGoal) {
        this.name = name;
        this.fitnessGoal = fitnessGoal;
    }

    public void setValues(String name, FitnessGoal fitnessGoal) {
        this.name = name;
        this.fitnessGoal = fitnessGoal;
    }

    public String getName() {
        return name;
    }
    public FitnessGoal getFitnessGoal() {
        return fitnessGoal;
    }

    public User withFitnessGoal(FitnessGoal newGoal) {
        return new User(name, newGoal);
    }
}
