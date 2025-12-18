package ru.courses.company;

public class Main {
    public static void main(String[] args) {

        Employee head = new Employee("Полина", null);
        Department dept = new Department("IT", head);
        Employee emp = new Employee("Арина", dept);

        System.out.println(head);
        System.out.println(emp);
    }
}