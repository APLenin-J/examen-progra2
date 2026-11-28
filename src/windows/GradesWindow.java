// Ref: P2-7B-ORION
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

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
        setMinimumSize(new Dimension(540, 360));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);
        
        // Datos iniciales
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

        MyPanel controlsPanel = new MyPanel(
                baseTheme, 10, new GridLayout(2, 1, 0, 8)
        );

        MyPanel formPanel = new MyPanel(
                baseTheme, 8, new GridBagLayout()
        );
        formPanel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));

        GridBagConstraints formConstraints = new GridBagConstraints();
        formConstraints.gridy = 0;
        formConstraints.fill = GridBagConstraints.HORIZONTAL;
        formConstraints.insets = new Insets(4, 5, 4, 5);

        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        subjectField.setColumns(15);
        subjectField.setPreferredSize(new Dimension(190, 36));

        MyTextField gradeField = new MyTextField("Nota (0-100)", baseTheme);
        gradeField.setColumns(8);
        gradeField.setPreferredSize(new Dimension(120, 36));

        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        addButton.setPreferredSize(new Dimension(110, 36));

        formConstraints.gridx = 0;
        formConstraints.weightx = 1.0;
        formPanel.add(subjectField, formConstraints);

        formConstraints.gridx = 1;
        formConstraints.weightx = 0.65;
        formPanel.add(gradeField, formConstraints);

        formConstraints.gridx = 2;
        formConstraints.weightx = 0.0;
        formPanel.add(addButton, formConstraints);

        MyPanel actionsPanel = new MyPanel(
                baseTheme, 8, new GridBagLayout()
        );
        actionsPanel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));

        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        deleteButton.setPreferredSize(new Dimension(110, 36));

        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);
        averageButton.setPreferredSize(new Dimension(120, 36));

        JLabel averageLabel = new JLabel(
                "Promedio (7B): " + String.format("%.2f", table.getAverage())
        );
        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(Font.BOLD, 16));
        averageLabel.setHorizontalAlignment(JLabel.LEFT);

        GridBagConstraints actionConstraints = new GridBagConstraints();
        actionConstraints.gridy = 0;
        actionConstraints.fill = GridBagConstraints.HORIZONTAL;
        actionConstraints.insets = new Insets(4, 5, 4, 5);

        actionConstraints.gridx = 0;
        actionConstraints.weightx = 0.0;
        actionsPanel.add(deleteButton, actionConstraints);

        actionConstraints.gridx = 1;
        actionsPanel.add(averageButton, actionConstraints);

        actionConstraints.gridx = 2;
        actionConstraints.weightx = 1.0;
        actionsPanel.add(averageLabel, actionConstraints);

        controlsPanel.add(formPanel);
        controlsPanel.add(actionsPanel);

        panel.add(controlsPanel, BorderLayout.SOUTH);

        addButton.addActionListener(event -> {
            String subject = subjectField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "La materia no puede estar vacía.",
                        "Dato inválido",
                        JOptionPane.ERROR_MESSAGE
                );
                subjectField.requestFocusInWindow();
                return;
            }

            if (gradeText.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Debes ingresar una nota entera entre 0 y 100.",
                        "Dato inválido",
                        JOptionPane.ERROR_MESSAGE
                );
                gradeField.requestFocusInWindow();
                return;
            }

            final int grade;

            try {
                grade = Integer.parseInt(gradeText);
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(
                        this,
                        "La nota debe ser un número entero.",
                        "Dato inválido",
                        JOptionPane.ERROR_MESSAGE
                );
                gradeField.requestFocusInWindow();
                return;
            }

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(
                        this,
                        "La nota debe estar entre 0 y 100.",
                        "Nota fuera de rango",
                        JOptionPane.ERROR_MESSAGE
                );
                gradeField.requestFocusInWindow();
                return;
            }

            table.addRow(new Object[] { subject, grade });

            subjectField.setText("");
            gradeField.setText("");
            subjectField.requestFocusInWindow();
        });

        deleteButton.addActionListener(event -> {
            if (!table.removeSelectedRow()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona una nota de la tabla para borrarla.",
                        "Sin selección",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });

        averageButton.addActionListener(event -> {
            if (table.isEmpty()) {
                averageLabel.setText("Promedio (7B): —");

                JOptionPane.showMessageDialog(
                        this,
                        "No hay notas para calcular el promedio.",
                        "Sin notas",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            double average = table.getAverage();

            averageLabel.setText(
                    "Promedio (7B): " + String.format("%.2f", average)
            );

            averageLabel.revalidate();
            averageLabel.repaint();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
