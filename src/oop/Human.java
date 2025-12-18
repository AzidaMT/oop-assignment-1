package oop;

public class Human {
    protected String name;
    protected int age;
    protected boolean isMale;
    public Human(String name, int age, boolean isMale) {
        this.name = name;
        this.age = age;
        this.isMale = isMale;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public boolean isMale() {
        return isMale;
    }
    public void setMale(boolean male) {
        isMale = male;
    }
    public void introduce() {
        System.out.println("Hello, my name is " + name);
    }
    public String getRole() {
        return "Human";
    }
}