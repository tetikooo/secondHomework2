package org.example;

public class exercise implements test1, test2,test3 {
    @Override
    public void printFirstName(String firstName) {
        System.out.println("შენი სახელი არის : "+firstName);

    }

    @Override
    public void printLastName(String lastName) {
        System.out.println("შენი სახელი არის : " +lastName);

    }

    @Override
    public void printAge(int age) {
        System.out.println("შენი ასაკი არის  " + age);

    }
}
