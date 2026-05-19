import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

// Patient Data Model
class Patient {
    int id;
    String name;
    int age;
    String disease;
    String doctor;

    Patient(int id, String name, int age, String disease, String doctor) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.doctor = doctor;
    }
}

// Main GUI Class
public class HospitalManagementGUI extends JFrame implements ActionListener {

    JTextField nameField, ageField, diseaseField, doctorField, idField;
    JButton addBtn, updateBtn, deleteBtn, clearBtn;
    JTable table;
    DefaultTableModel tableModel;
    ArrayList<Patient> list = new ArrayList<>();
    int idCounter = 1;

    // Constructor — Building the Window
    HospitalManagementGUI() {
        setTitle("Hospital Patient Management System");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel — Input Fields
        JPanel topPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        topPanel.add(new JLabel("Patient ID:"));
        idField = new JTextField();
        topPanel.add(idField);

        topPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        topPanel.add(nameField);

        topPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        topPanel.add(ageField);

        topPanel.add(new JLabel("Disease:"));
        diseaseField = new JTextField();
        topPanel.add(diseaseField);

        topPanel.add(new JLabel("Doctor:"));
        doctorField = new JTextField();
        topPanel.add(doctorField);

        add(topPanel, BorderLayout.NORTH);

        // Middle Panel — Buttons
        JPanel btnPanel = new JPanel(new FlowLayout());

        addBtn = new JButton("Add Patient");
        updateBtn = new JButton("Update Patient");
        deleteBtn = new JButton("Delete Patient");
        clearBtn = new JButton("Clear");

        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(clearBtn);

        add(btnPanel, BorderLayout.CENTER);

        // Bottom Panel — Table
        String[] columns = {"ID", "Name", "Age", "Disease", "Doctor"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        // Row Click — Auto Fill Fields
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                ageField.setText(tableModel.getValueAt(row, 2).toString());
                diseaseField.setText(tableModel.getValueAt(row, 3).toString());
                doctorField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    // READ — Refresh Table from ArrayList
    void refreshTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < list.size(); i++) {
            Patient p = list.get(i);
            Object[] row = {p.id, p.name, p.age, p.disease, p.doctor};
            tableModel.addRow(row);
        }
    }

    // Clear all input fields
    void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        diseaseField.setText("");
        doctorField.setText("");
    }

    // Button Click Handler — All CRUD Operations
    public void actionPerformed(ActionEvent e) {

        // CREATE — Add Patient
        if (e.getSource() == addBtn) {
            if (nameField.getText().equals("") || ageField.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }
            try {
                int age = Integer.parseInt(ageField.getText());
                Patient p = new Patient(idCounter, nameField.getText(),
                        age, diseaseField.getText(), doctorField.getText());
                list.add(p);
                idCounter++;
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Patient added successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a number!");
            }
        }

        // UPDATE — Update Patient
        else if (e.getSource() == updateBtn) {
            try {
                int id = Integer.parseInt(idField.getText());
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id == id) {
                        list.get(i).name    = nameField.getText();
                        list.get(i).age     = Integer.parseInt(ageField.getText());
                        list.get(i).disease = diseaseField.getText();
                        list.get(i).doctor  = doctorField.getText();
                        break;
                    }
                }
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Patient updated successfully!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid ID!");
            }
        }

        // DELETE — Delete Patient
        else if (e.getSource() == deleteBtn) {
            try {
                int id = Integer.parseInt(idField.getText());
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id == id) {
                        list.remove(i);
                        break;
                    }
                }
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Patient deleted!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid ID!");
            }
        }

        // CLEAR — Clear Fields
        else if (e.getSource() == clearBtn) {
            clearFields();
        }
    }

    // Main Method
    public static void main(String[] args) {
        new HospitalManagementGUI();
    }
}