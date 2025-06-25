package com.example.Student_Management_App;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class StudentRepository {
    HashMap<Integer,student> studentDb = new HashMap<>();
    HashMap<Integer,Teacher> teacherDb = new HashMap<>();
HashMap<Integer, List<Integer>> teacherStudentsDb = new HashMap<>();


    public student getstudent(String admNo) {
        return studentDb.get(admNo);
    }
        public student getStudentByPathVariable(String admNo){
            return studentDb.get(admNo);
        }
        public void addStudent(student student){
            studentDb.put(student.getAdmNo(), student);
        }
        public void addTeacher(Teacher teacher){
        teacherDb.put(teacher.getId(),teacher);
        }
        public Teacher getTeacherByName(String name) {
        for(Integer teacherId: teacherDb.keySet()){
            if(teacherDb.get(teacherId).getName().equals(name)){
                return teacherDb.get(teacherId);
            }
        }
        return null;
        }
        public List<String> getAllStudents(){
        List<String>students = new ArrayList<>();
        for(Integer id: studentDb.keySet()){
            students.add(studentDb.get(id).getName());

        }
        return students;
        }

    public void deleteTeacherByName(String teacherName) {
        int teacherId = -1;
        for(Integer id: teacherDb.keySet()){
            if(teacherDb.get(id).getName().equals(teacherName)){
                teacherId = id;
                break;
            }
        }
        if(teacherId!=-1){
            teacherDb.remove(teacherId);
            teacherStudentsDb.remove(teacherId);
        }

    }

    public void addStudentTeacherPair(Integer studentId, Integer teacherId) {

        if(studentDb.containsKey(studentId) && teacherDb.containsKey(teacherId)){
            if(teacherStudentsDb.containsKey(teacherId)){
                teacherStudentsDb.put(teacherId, new ArrayList<>());
            }
            teacherStudentsDb.get(teacherId).add(studentId);
        }
    }


    public List<String> getStudentByTeacherId(Integer teacherId) {
        List<Integer> studentId = teacherStudentsDb.get(teacherId);
        List<String> student = new ArrayList<>();
        if(studentId!=null) {
            for (int studentIds : studentId) student.add(studentDb.get(studentIds).getName());
        }
        return student;
    }
}


