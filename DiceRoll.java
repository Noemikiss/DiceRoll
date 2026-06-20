import java.util.Random;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DiceRoll {

    private Random random = new Random();
    private JLabel resultLabel;

    public DiceRoll() {
        // Create frame
        JFrame frame = new JFrame("Dice Roller");

        // Create panel
        JPanel panel = new JPanel();

        // Create button
        JButton rollButton = new JButton("Roll Dice");

        // Create label
        resultLabel = new JLabel("Click the button to roll!");

        // Add button action
        rollButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                rollDice();
            }
        });

        // Add components to panel
        panel.add(rollButton);
        panel.add(resultLabel);

        // Add panel to frame
        frame.add(panel);

        // Set size
        frame.setSize(300, 150);

        // Close app when X is clicked ✅
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Show window
        frame.setVisible(true);
    }

    private void rollDice() {
        int dice1 = random.nextInt(6) + 1; // 1–6
        int dice2 = random.nextInt(6) + 1;

        int sum = dice1 + dice2;

        resultLabel.setText("Rolled: " + dice1 + " + " + dice2 + " = " + sum);
    }

    public static void main(String[] args) {
        new DiceRoll();
    }
}