package com.example.last_web.DAO;

import java.util.List;
import com.example.last_web.DTO.StudentDTO;

public interface StudentDAO {
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(int id);
    void insertStudent(StudentDTO dto);
    void updateStudent(StudentDTO dto);
    void deleteStudent(int id);
}