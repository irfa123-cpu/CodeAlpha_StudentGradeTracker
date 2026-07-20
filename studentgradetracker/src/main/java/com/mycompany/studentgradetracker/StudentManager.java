/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgradetracker;

/**
 *
 * @author PMYLS
 */
import java.util.ArrayList;
public class StudentManager {
 private ArrayList<Student> students;   
 public StudentManager(){
     students = new ArrayList<>();}
 public void addStudent(Student student){
     students.add(student);
 } 
 public ArrayList<Student> getAllStudents(){
     return students;
 }
 public double calculateAverage(){
    if(students.isEmpty()){
        return 0;
    }
    double total=0;
     for (Student student : students ){
         total += student.getMarks(); 
     }
             return total/students.size();
             
  }
 public Student getHighestStudent(){
     if(students.isEmpty()){
         return null;
     }
     Student highest = students.get(0);
     for(Student student : students){
         if(student.getMarks()> highest.getMarks()){
             highest = student;
         }
     }
 return highest;
 }
 public Student getlowestStudent(){
     if(students.isEmpty()){
         return null;
     }
     Student lowest = students.get(0);
     for(Student student : students){
         if(student.getMarks()< lowest.getMarks()){
             lowest = student;
         }
     }
 return lowest;
  } }
