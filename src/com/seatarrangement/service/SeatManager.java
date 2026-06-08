package com.seatarrangement.service;

import java.util.ArrayList;
import java.util.List;

import com.seatarrangement.model.Student;

public class SeatManager {

    private List<Student> students;

    public SeatManager() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(int index) {
        students.remove(index);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void generateSeats() {

        for(int i = 0; i < students.size(); i++) {

            students.get(i).setSeatNumber(i + 1);

        }
    }
}