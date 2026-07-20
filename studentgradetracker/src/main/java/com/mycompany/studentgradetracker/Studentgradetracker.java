/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentgradetracker;

/**
 *
 * @author PMYLS
 */
import javax.swing.*;
import java.awt.event.*;
public class Studentgradetracker extends JFrame{




    JLabel lblName, lblMarks;
    JTextField txtName, txtMarks;
    JButton btnAdd, btnSummary, btnClear;
    JTextArea txtArea;
    JScrollPane scrollPane;

    StudentManager manager = new StudentManager();

    public Studentgradetracker() {

        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblName = new JLabel("Student Name:");
        lblName.setBounds(20, 20, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(130, 20, 150, 25);
        add(txtName);

        lblMarks = new JLabel("Marks:");
        lblMarks.setBounds(20, 60, 100, 25);
        add(lblMarks);

        txtMarks = new JTextField();
        txtMarks.setBounds(130, 60, 150, 25);
        add(txtMarks);

        btnAdd = new JButton("Add Student");
        btnAdd.setBounds(20, 100, 120, 30);
        add(btnAdd);

        btnSummary = new JButton("Show Summary");
        btnSummary.setBounds(150, 100, 140, 30);
        add(btnSummary);

        btnClear = new JButton("Clear");
        btnClear.setBounds(300, 100, 100, 30);
        add(btnClear);

        txtArea = new JTextArea();
        scrollPane = new JScrollPane(txtArea);
        scrollPane.setBounds(20, 150, 440, 280);
        add(scrollPane);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = txtName.getText();
                double marks = Double.parseDouble(txtMarks.getText());

                Student student = new Student(name, marks);
                manager.addStudent(student);

                txtArea.append(student.toString() + "\n");

                txtName.setText("");
                txtMarks.setText("");
            }
        });

        btnSummary.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                txtArea.append("\nAverage = " + manager.calculateAverage());

                Student highest = manager.getHighestStudent();
                Student lowest = manager.getlowestStudent();
                if (highest != null)
                    txtArea.append("\nHighest = " + highest);

                if (lowest != null)
                    txtArea.append("\nLowest = " + lowest);
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                txtName.setText("");
                txtMarks.setText("");
                txtArea.setText("");

            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {

        new Studentgradetracker();

    }
}

    
        
    

