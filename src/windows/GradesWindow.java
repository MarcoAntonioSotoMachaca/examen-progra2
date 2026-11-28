// Ref: P2-7B-ORION
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        // mock data
        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        // formulario para agregar notas
        MyPanel formPanel = new MyPanel(
                baseTheme, 10,
                new GridLayout(2, 1, 0, 5));

        // panel para los campos y el boton agregar
        MyPanel inputPanel = new MyPanel(
                baseTheme, 10,
                new FlowLayout(FlowLayout.CENTER, 10, 5));
        inputPanel.setBorderColor(null);

        // panel para las acciones de la tabla
        MyPanel actionPanel = new MyPanel(
                baseTheme, 10,
                new FlowLayout(FlowLayout.CENTER, 10, 5));
        actionPanel.setBorderColor(null);

        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        subjectField.setPreferredSize(new Dimension(150, 32));

        MyTextField gradeField = new MyTextField("Nota", baseTheme);
        gradeField.setPreferredSize(new Dimension(100, 32));

        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        addButton.setPreferredSize(new Dimension(100, 32));

        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        deleteButton.setPreferredSize(new Dimension(100, 32));

        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);
        averageButton.setPreferredSize(new Dimension(100, 32));

        JLabel averageLabel = new JLabel("Promedio (7B): " + String.format("%.2f", table.getAverage()));
        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(0, 14));

        inputPanel.add(subjectField);
        inputPanel.add(gradeField);
        inputPanel.add(addButton);

        actionPanel.add(deleteButton);
        actionPanel.add(averageButton);
        actionPanel.add(averageLabel);

        formPanel.add(inputPanel);
        formPanel.add(actionPanel);

        // evento del boton agregar
        addButton.addActionListener((event) -> {
            String subject = subjectField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Ingrese el nombre de la materia.");
                subjectField.requestFocus();
                return;
            }

            int grade;

            try {
                grade = Integer.parseInt(gradeText);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "La nota debe ser un numero entero.");
                gradeField.requestFocus();
                return;
            }

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this,
                        "La nota debe estar entre 0 y 100.");
                gradeField.requestFocus();
                return;
            }

            table.addRow(new Object[] { subject, grade });

            // actualizar el promedio despues de agregar una nota
            double average = table.getAverage();
            averageLabel.setText("Promedio (7B): " + String.format("%.2f", average));

            subjectField.setText("");
            gradeField.setText("");
            subjectField.requestFocus();
        });

        // evento del boton borrar
        deleteButton.addActionListener((event) -> {
            if (!table.removeSelectedRow()) {
                JOptionPane.showMessageDialog(this,
                        "Seleccione una nota para borrar.");
            } else if (table.getRowCount() == 0) {
                averageLabel.setText("Promedio (7B): --");
            } else {
                double average = table.getAverage();
                averageLabel.setText("Promedio (7B): " + String.format("%.2f", average));
            }
        });

        // evento del boton promedio
        averageButton.addActionListener((event) -> {
            if (table.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No hay notas.");
                averageLabel.setText("Promedio (7B): --");
                return;
            }

            double average = table.getAverage();
            averageLabel.setText("Promedio (7B): " + String.format("%.2f", average));
        });

        panel.add(formPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
