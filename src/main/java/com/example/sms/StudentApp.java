package com.example.sms;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StudentApp {

    private final StudentDAO dao = new StudentDAO();

    private JTextField idField;
    private JTextField nameField;
    private JTextField surnameField;
    private JTextField ageField;
    private JTextArea outputArea;

    public StudentApp() {
        dao.createTableIfNotExists();
        createUI();
        refreshList();
    }

    private void createUI() {
        JFrame frame = new JFrame("Student Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 420);
        frame.setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 8, 8));

        formPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Surname:"));
        surnameField = new JTextField();
        formPanel.add(surnameField);

        formPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        formPanel.add(ageField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton addButton = new JButton("Add");
        JButton deleteButton = new JButton("Delete by ID");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        addButton.addActionListener(e -> addStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> refreshList());

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLayout(new BorderLayout());
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private void addStudent() {
        String idText = idField.getText().trim();
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();
        String ageText = ageField.getText().trim();

        if (idText.isEmpty() || ageText.isEmpty() || name.isEmpty() || surname.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all fields.");
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            int age = Integer.parseInt(ageText);

            dao.addStudent(new Student(id, name, surname, age));
            clearFields();
            refreshList();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID and Age must be numbers.");
        }
    }

    private void deleteStudent() {
        String text = idField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter an ID to delete.");
            return;
        }

        try {
            int id = Integer.parseInt(text);
            dao.deleteStudent(id);
            refreshList();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "ID must be a number.");
        }
    }

    private void refreshList() {
        List<Student> students = dao.getAllStudents();
        outputArea.setText("");
        outputArea.append("ID    Name       Surname     Age\n");
        outputArea.append("---------------------------------\n");

        for (Student s : students) {
            String line = String.format("%-5d %-10s %-10s %-3d%n",
                    s.getId(), s.getName(), s.getSurname(), s.getAge());
            outputArea.append(line);
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        surnameField.setText("");
        ageField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentApp::new);
    }
}
