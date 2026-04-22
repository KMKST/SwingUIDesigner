import javax.swing.*;

public class BMIForm extends JFrame {
    private JPanel mainPanel;
    private JTextField weightField;
    private JTextField heightField;
    private JButton calculateButton;
    private JLabel resultLabel;

    public BMIForm() {
        setContentPane(mainPanel);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        calculateButton.addActionListener(e -> calculateBMI());

        setVisible(true);
    }

    private void calculateBMI() {
        try {
            double weight = Double.parseDouble(weightField.getText());
            double heightCm = Double.parseDouble(heightField.getText());

            double heightM = heightCm / 100;

            double bmi = weight / (heightM * heightM);

            String status;
            if (bmi < 18.5) status = "Niedowaga";
            else if (bmi < 25) status = "Normalna waga";
            else if (bmi < 30) status = "Nadwaga";
            else status = "Otyłość";

            resultLabel.setText(String.format("BMI: %.2f (%s)", bmi, status));

        } catch (NumberFormatException ex) {
            resultLabel.setText("Błąd! Podaj liczby.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BMIForm::new);
    }
}