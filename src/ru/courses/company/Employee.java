package ru.courses.company;

class Employee {
    String name;
    Department department;

    Employee(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    @Override
    public String toString() {
        if (this == department.head) {
            return name + " начальник отдела " + department.name;
        }
        return name + " работает в отделе " + department.name +
                ", начальник которого " + department.head.name;
    }
}