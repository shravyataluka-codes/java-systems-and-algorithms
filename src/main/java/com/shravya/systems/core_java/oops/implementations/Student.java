
package com.shravya.systems.core_java.oops.implementations;

public class Student {

    private String name;
    private int age;

    // No-argument constructor
    public Student() {
        this("Unknown", 0);
    }

    // One-argument constructor
    public Student(String name) {
        this(name, 18);
    }

    // Two-argument constructor
    public Student(String name, int age) {
        this.name = name;
        setAge(age);
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter with validation
    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException(
                    "Age must be between 0 and 120"
            );
        }

        this.age = age;
    }

    public void study() {
        System.out.println(name + " is studying");
    }

    public static void main(String[] args) {

        Student s1 = new Student("Shravya", 19);
        Student s2 = new Student("Taluka");
        Student s3 = new Student();

        s1.setAge(20);

        System.out.println(s1.getName() + " - " + s1.getAge());
        System.out.println(s2.getName() + " - " + s2.getAge());
        System.out.println(s3.getName() + " - " + s3.getAge());

        s1.study();
        s2.study();
        s3.study();
    }
}
