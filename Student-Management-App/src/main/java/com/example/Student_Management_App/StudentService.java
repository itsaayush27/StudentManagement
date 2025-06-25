package com.example.Student_Management_App;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public student getstudent(String admNo) {
        int admNoInt = Integer.parseInt(admNo);
        return studentRepository.getstudent(admNo);

    }

    public student getStudentByPathVariable(String admNo) {
        return studentRepository.getStudentByPathVariable(admNo);
    }

    public String addStudent(student student) {
        studentRepository.addStudent(student);
        return "Student added successfully!";
    }

    public String addTeacher(Teacher teacher) {
        studentRepository.addTeacher(teacher);
        return "Teacher added succesfully";
    }

    public Teacher getTeacherByName(String name) {
        Teacher teacher = studentRepository.getTeacherByName(name);
        return teacher;
    }

    public List<String> getAllStudents(){
        return studentRepository.getAllStudents();
    }

    public void deleteTeacherByName(String teacherName) {
        studentRepository.deleteTeacherByName(teacherName);
    }

    public void addStudentTeacherPair(Integer studentId, Integer teacherId) {
        studentRepository.addStudentTeacherPair(studentId, teacherId);
    }

    public List<String> getStudentByTeacherId(Integer teacherId) {
        return studentRepository.getStudentByTeacherId(teacherId);
    }
}


