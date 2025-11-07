package com.demo.lambda;

import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Natural order: sort by ID
    public int compareTo(Student s) {
        return this.id - s.id;
    }
}

public class ComparableExample {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(3, "Nitesh"));
        list.add(new Student(1, "Aurus"));
        list.add(new Student(2, "Kharose"));

        Collections.sort(list); // uses compareTo()
        for (Student s : list) {
            System.out.println(s.id + " " + s.name);
        }
    }
}
