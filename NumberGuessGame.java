import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessGame extends JFrame implements ActionListener {
    private int randomNumber;
    private int attempts;
    private JTextField guessField;
    private JTextArea resultArea;
    private JButton guessBtn, resetBtn;

    public NumberGuessGame() {
        setTitle("Number Guessing Game");
        setSize(550, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(215, 235, 255));

        // ***** Header *****
        JPanel header = new JPanel();
        header.setBackground(new Color(0, 102, 204));
        JLabel title = new JLabel("🎯 Number Guessing Game");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // ***** Center UI *****
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        centerPanel.setBackground(new Color(230, 245, 255));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel instruction = new JLabel("Guess a number between 1 - 100");
        instruction.setFont(new Font("Arial", Font.BOLD, 18));
        instruction.setHorizontalAlignment(JLabel.CENTER);
        centerPanel.add(instruction);

        guessField = new JTextField(10);
        guessField.setBackground(new Color(255, 255, 200));
        guessField.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(new Color(230, 245, 255));
        inputPanel.add(new JLabel("Enter your guess: "));
        inputPanel.add(guessField);
        centerPanel.add(inputPanel);

        add(centerPanel, BorderLayout.CENTER);

        // ***** Buttons *****
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(215, 235, 255));

        guessBtn = new JButton("Guess");
        resetBtn = new JButton("Play Again");

        styleButton(guessBtn, new Color(46, 134, 193));
        styleButton(resetBtn, new Color(241, 90, 90));

        buttonPanel.add(guessBtn);
        buttonPanel.add(resetBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // ***** Result Area *****
        resultArea = new JTextArea(8, 50);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 15));
        resultArea.setBackground(new Color(240, 255, 240));
        resultArea.setBorder(BorderFactory.createTitledBorder("Game Status"));
        add(new JScrollPane(resultArea), BorderLayout.EAST);

        guessBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        resetGame();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
    }

    private void resetGame() {
        Random rand = new Random();
        randomNumber = rand.nextInt(100) + 1;
        attempts = 0;
        guessField.setText("");
        resultArea.setText("🔄 New Game Started!\nTry your luck 🎯");
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == guessBtn) {
            try {
                int guess = Integer.parseInt(guessField.getText());
                attempts++;

                if (guess < 1 || guess > 100) {
                    resultArea.append("\n⚠ Enter a number between 1 and 100!");
                }
                else if (guess < randomNumber) {
                    resultArea.append("\n↑ Too Low! Try again!");
                }
                else if (guess > randomNumber) {
                    resultArea.append("\n↓ Too High! Keep trying!");
                }
                else {
                    resultArea.append("\n🎉 CORRECT! You guessed in " + attempts + " attempts!");
                }
            }
            catch (NumberFormatException ex) {
                resultArea.append("\n⚠ Please enter a valid number!");
            }
        }
        else if (e.getSource() == resetBtn) {
            resetGame();
        }
    }

    public static void main(String[] args) {
        new NumberGuessGame();
    }
}
