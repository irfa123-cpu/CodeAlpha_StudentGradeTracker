/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentgradetracker;

/**
 *
 * @author PMYLS
 */
public class Student {
    private String name;
    private double marks;
    Student(String name,double marks){
        this.name=name;
        this.marks=marks;
    }
    public String getName(){
        return this.name;
    }
    public double getMarks(){
        return this.marks;
    }
        @Override
        public String toString(){
        return "NAME : " + name + " , Marks:" + marks;
    
    }
}
