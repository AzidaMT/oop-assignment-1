package oop;

public class Student extends Human {
    private String program;
    private float creditsCompleted;
    public Student(String name, int age, boolean isMale,
                   String program, float creditsCompleted) {
        super(name, age, isMale);
        this.program = program;
        this.creditsCompleted = creditsCompleted;
    }
    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public float getCreditsCompleted() {
        return creditsCompleted;
    }

    public void setCreditsCompleted(float creditsCompleted) {
        this.creditsCompleted = creditsCompleted;
    }
    @Override
    public String getRole() {
        return "Student";
    }
}
