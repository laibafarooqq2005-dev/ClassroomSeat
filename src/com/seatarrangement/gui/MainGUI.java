package com.seatarrangement.gui;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import com.seatarrangement.service.SeatManager;

public class MainGUI extends JFrame {

    private SeatManager seatManager = new SeatManager();
    private JTextField txtName;
    private JTextField txtRoll;
    private JButton btnAdd;
    private JButton btnRemove;
    private JButton btnGenerate;
    private JButton btnSearch;
    private JButton btnSave;
    private JButton btnLoad;
    private JTable table;
    private DefaultTableModel model;

    public MainGUI() {

        setTitle("Classroom Seat Arrangement System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblName = new JLabel("Student Name:");
        lblName.setBounds(20, 20, 100, 25);
        add(lblName);

        JLabel lblRoll = new JLabel("Roll Number:");
        lblRoll.setBounds(20, 60, 100, 25);
        add(lblRoll);

        txtName = new JTextField();
        txtName.setBounds(130, 20, 150, 25);
        add(txtName);

        txtRoll = new JTextField();
        txtRoll.setBounds(130, 60, 150, 25);
        add(txtRoll);

        btnAdd = new JButton("Add Student");
        btnAdd.setBounds(320, 20, 150, 30);
        add(btnAdd);

        btnRemove = new JButton("Remove Student");
        btnRemove.setBounds(500, 20, 170, 30);
        add(btnRemove);

        btnGenerate = new JButton("Generate Seats");
        btnGenerate.setBounds(320, 60, 170, 30);
        add(btnGenerate);

        btnSearch = new JButton("Search Seat");
        btnSearch.setBounds(520, 60, 150, 30);
        add(btnSearch);

        btnSave = new JButton("Save");
        btnSave.setBounds(680, 20, 90, 30);
        add(btnSave);

        btnLoad = new JButton("Load");
        btnLoad.setBounds(680, 60, 90, 30);
        add(btnLoad);

        String[] columns = {
                "Student Name",
                "Roll Number",
                "Seat Number"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 120, 740, 350);
        add(scrollPane);

        btnAdd.addActionListener(e -> {
            try {
                String name = txtName.getText();
                String roll = txtRoll.getText();

                if (name.isEmpty())
                    throw new Exception("Student Name is required");

                if (roll.isEmpty())
                    throw new Exception("Roll Number is required");

                Integer.parseInt(roll);

                model.addRow(new Object[]{name, roll, "Not Assigned"});

                txtName.setText("");
                txtRoll.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Roll Number must be numeric");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        btnRemove.addActionListener(e -> {
            try {
                int selectedRow = table.getSelectedRow();

                if (selectedRow == -1)
                    throw new Exception("Select a row first");

                model.removeRow(selectedRow);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        btnGenerate.addActionListener(e -> {
            try {
                if (model.getRowCount() == 0)
                    throw new Exception("No students available");

                for (int i = 0; i < model.getRowCount(); i++) {
                    model.setValueAt(i + 1, i, 2);
                }

                JOptionPane.showMessageDialog(null, "Seats Generated Successfully");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        btnSearch.addActionListener(e -> {
            try {
                String roll = JOptionPane.showInputDialog("Enter Roll Number");

                if (roll == null || roll.isEmpty())
                    throw new Exception("Roll Number is required");

                boolean found = false;

                for (int i = 0; i < model.getRowCount(); i++) {
                    String tableRoll = model.getValueAt(i, 1).toString();

                    if (tableRoll.equals(roll)) {
                        String name = model.getValueAt(i, 0).toString();
                        String seat = model.getValueAt(i, 2).toString();

                        JOptionPane.showMessageDialog(
                                null,
                                "Student: " + name + "\nSeat Number: " + seat);

                        found = true;
                        break;
                    }
                }

                if (!found)
                    throw new Exception("Student not found");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        btnSave.addActionListener(e -> {
            try {
                if (model.getRowCount() == 0)
                    throw new Exception("No data available to save");

                FileWriter writer = new FileWriter("students.txt");

                for (int i = 0; i < model.getRowCount(); i++) {
                    writer.write(
                            model.getValueAt(i, 0) + "," +
                            model.getValueAt(i, 1) + "," +
                            model.getValueAt(i, 2) + "\n");
                }

                writer.close();

                JOptionPane.showMessageDialog(null, "Data Saved");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        btnLoad.addActionListener(e -> {
            try {
                model.setRowCount(0);

                BufferedReader reader =
                        new BufferedReader(new FileReader("students.txt"));

                String line;

                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",");
                    model.addRow(data);
                }

                reader.close();

                JOptionPane.showMessageDialog(null, "Data Loaded");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });

        setVisible(true);
    }
}