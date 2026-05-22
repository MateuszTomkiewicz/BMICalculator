import javax.swing.*;

public class BMICalculator extends JFrame {

    private JPanel mainPanel;
    private JTextField weightField;
    private JTextField heightField;
    private JButton calculateButton;
    private JLabel resultLabel;

    public BMICalculator() {

        setContentPane(mainPanel);

        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        calculateButton.addActionListener(e -> {

            try {

                double weight = Double.parseDouble(weightField.getText());
                double height = Double.parseDouble(heightField.getText()) / 100;

                double bmi = weight / (height * height);

                resultLabel.setText("BMI = " + String.format("%.2f", bmi));

            } catch (Exception ex) {

                resultLabel.setText("Błąd danych!");
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(BMICalculator::new);
    }
}