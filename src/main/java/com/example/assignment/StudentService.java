package com.example.assignment;

import org.apache.tomcat.util.http.fileupload.ByteArrayOutputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    //Create a student
    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    //Get all students
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    //Get student by id
    public Optional<Student> getStudentById(Long id){
        return studentRepository.findById(id);
    }

    //Delete Student by id
    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }

    public ByteArrayInputStream generateExcel() {
        List<Student> students = studentRepository.findAll();

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Students");
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Roll No", "Name", "Age", "Branch", "Year"};

            for (int i = 0; i < headers.length; i++) {
                headerRow.createCell(i).setCellValue(headers[i]);
            }

            int rowNum = 1;
            for (Student student : students) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(student.getRollNo());
                row.createCell(1).setCellValue(student.getName());
                row.createCell(2).setCellValue(student.getAge());
                row.createCell(3).setCellValue(student.getBranch());
                row.createCell(4).setCellValue(student.getYear());
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("Error generating Excel file", e);
        }
    }
}
