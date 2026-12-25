package com.siva.emp_Management_Service;

public class Employee {
    int id;
    String name;
    String department;
    long salary;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public Employee(long salary, String name, int id, String department) {
        this.salary = salary;
        this.name = name;
        this.id = id;
        this.department = department;
    }
}
