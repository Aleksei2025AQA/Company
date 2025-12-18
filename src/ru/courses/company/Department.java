package ru.courses.company;

class Department {
    String name;
    Employee head;

    Department(String name, Employee head) {
        this.name = name;
        this.head = head;
        head.department = this;
    }
}