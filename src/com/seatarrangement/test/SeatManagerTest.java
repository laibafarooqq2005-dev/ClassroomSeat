package com.seatarrangement.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.seatarrangement.model.Student;
import com.seatarrangement.service.SeatManager;

public class SeatManagerTest {

    @Test
    public void testAddStudent() {

        SeatManager manager =
                new SeatManager();

        manager.addStudent(
                new Student("Ali", "101"));

        assertEquals(
                1,
                manager.getStudents().size());

    }

    @Test
    public void testGenerateSeats() {

        SeatManager manager =
                new SeatManager();

        manager.addStudent(
                new Student("Ali", "101"));

        manager.generateSeats();

        assertEquals(
                1,
                manager.getStudents()
                       .get(0)
                       .getSeatNumber());

    }

    @Test
    public void testAddMultipleStudents() {

        SeatManager manager =
                new SeatManager();

        manager.addStudent(
                new Student("Ali", "101"));

        manager.addStudent(
                new Student("Ahmed", "102"));

        manager.addStudent(
                new Student("Sara", "103"));

        assertEquals(
                3,
                manager.getStudents().size());

    }

    @Test
    public void testFirstSeatNumber() {

        SeatManager manager =
                new SeatManager();

        manager.addStudent(
                new Student("Ali", "101"));

        manager.addStudent(
                new Student("Ahmed", "102"));

        manager.generateSeats();

        assertEquals(
                1,
                manager.getStudents()
                       .get(0)
                       .getSeatNumber());

    }

    @Test
    public void testSecondSeatNumber() {

        SeatManager manager =
                new SeatManager();

        manager.addStudent(
                new Student("Ali", "101"));

        manager.addStudent(
                new Student("Ahmed", "102"));

        manager.generateSeats();

        assertEquals(
                2,
                manager.getStudents()
                       .get(1)
                       .getSeatNumber());

    }

    @Test
    public void testStudentName() {

        Student student =
                new Student("Ali", "101");

        assertEquals(
                "Ali",
                student.getName());

    }

    @Test
    public void testStudentRollNumber() {

        Student student =
                new Student("Ali", "101");

        assertEquals(
                "101",
                student.getRollNumber());

    }

}