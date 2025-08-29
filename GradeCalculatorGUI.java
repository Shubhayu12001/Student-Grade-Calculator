import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GradeCalculatorGUI extends JFrame implements ActionListener {
    private JTextField subjectsField, marksField;
    private JTextArea resultArea;
    private JButton addBtn, calcBtn;
    private int total = 0, count = 0;

    public GradeCalculatorGUI() {
        setTitle("Grade Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        subjectsField = new JTextField(5);
        marksField = new JTextField(5);
        addBtn = new JButton("Add Marks");
        calcBtn = new JButton("Calculate Grade");
        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);

        add(new JLabel("Enter Marks (out of 100): "));
        add(marksField);
        add(addBtn);
        add(calcBtn);
        add(new JScrollPane(resultArea));

        addBtn.addActionListener(this);
        calcBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            try {
                int marks = Integer.parseInt(marksField.getText());
                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(this, "Marks must be 0-100!");
                } else {
                    total += marks;
                    count++;
                    resultArea.append("Subject " + count + ": " + marks + "\n");
                }
                marksField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid number!");
            }
        } else if (e.getSource() == calcBtn) {
            if (count == 0) return;
            double avg = (double) total / count;
            String grade;
            if (avg >= 90) grade = "A";
            else if (avg >= 75) grade = "B";
            else if (avg >= 60) grade = "C";
            else if (avg >= 40) grade = "D";
            else grade = "F";

            resultArea.append("\nTotal: " + total + "\nAverage: " + avg + "%\nGrade: " + grade + "\n");
        }
    }

    public static void main(String[] args) {
        new GradeCalculatorGUI();
    }
}
