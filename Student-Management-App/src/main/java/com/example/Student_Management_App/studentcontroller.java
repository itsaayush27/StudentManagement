package com.example.Student_Management_App;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class studentcontroller {

    @Autowired
    private StudentService studentService;

    // GET: /student/get-student?id=5000
    @GetMapping("/get-student")
    public ResponseEntity<student> getStudent(@RequestParam("id") String admNo) {
        student student = studentService.getstudent(admNo);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    // GET: /student/get-student-by-path/1000
    @GetMapping("/get-student-by-path/{id}")
    public ResponseEntity<student> getStudentByPathVariable(@PathVariable("id") String admNo) {
        student student = studentService.getStudentByPathVariable(admNo);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    // POST: /student/add
    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody student student) {
        String message = studentService.addStudent(student);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }
@PostMapping("/add-teacher")
    public ResponseEntity<String> addTeacher(@RequestBody Teacher teacher){
        String message = studentService.addTeacher(teacher);
    HttpStatusCode body;
    return new ResponseEntity<>(message, HttpStatus.CREATED);
    }
    // get to find a teacher name by name
    @GetMapping("/get-teacher-by-name/{name}")
    public ResponseEntity<Teacher> getTeacherByName(@PathVariable("name") String name){
        Teacher teacher = studentService.getTeacherByName(name);
        return new ResponseEntity<>(teacher,HttpStatus.FOUND);

    }
    @GetMapping("/get-all-students")
    public ResponseEntity<List<String>> getAllStudents(){
        List<String> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    @DeleteMapping("/delete-teacher-by-name")
    public ResponseEntity<String> deleteTeacherByName(@RequestParam("name") String teacherName){
        studentService.deleteTeacherByName(teacherName);
        return new ResponseEntity<>("Teacher deleted succesfully", HttpStatus.ACCEPTED );
    }
    @PutMapping("/add-student-teacher-pair")
    public ResponseEntity<String> getStudentTeacherPair(@RequestParam Integer studentId,
                                                                @RequestParam Integer teacherId){
        studentService.addStudentTeacherPair(studentId,teacherId);
        return new ResponseEntity<>("Student Teacher pair added!!",HttpStatus.ACCEPTED);
    }
    @GetMapping("/get-students-by-teacher-id/{teacherId}")
    public ResponseEntity<List<String>> getStudentsByTeacherId(@PathVariable Integer teacherId){
        List<String> students = studentService.getStudentByTeacherId(teacherId);
        return new ResponseEntity<>(students, HttpStatus.FOUND);
    }
}

