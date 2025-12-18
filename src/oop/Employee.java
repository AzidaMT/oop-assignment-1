package oop;

public class Employee extends Human {
    private String workPlace;
    private float experience;
    public static String companyName = "MT Group";
    public Employee(String name, int age, boolean isMale,
                    String workPlace, float experience) {
        super(name, age, isMale);
        this.workPlace = workPlace;
        this.experience = experience;
    }
    public String getPosition() {
        return workPlace;
    }
    public void setPosition(String position) {
        this.workPlace = workPlace;
    }

    public float getSalary() {
        return experience;
    }

    public void setSalary(float salary) {
        this.experience = experience;
    }
    @Override
    public String getRole() {
        return "Employee";
    }

}
