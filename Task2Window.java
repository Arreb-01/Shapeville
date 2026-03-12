import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.Set;

/**
 * Task2Window provides the UI and logic for the "Angle Identification
 * Challenge" in Shapeville.
 * <p>
 * Users enter an angle value and identify its type (acute, right, obtuse,
 * straight, reflex).
 * The game displays the corresponding angle image, tracks the user's score, and
 * provides feedback.
 * When all angle types are identified, the score and progress are updated on
 * the main page.
 * </p>
 *
 * Features:
 * <ul>
 * <li>Angle input and validation</li>
 * <li>Angle type identification with feedback and scoring</li>
 * <li>Displays angle images and correct answers</li>
 * <li>Integration with the main homepage and KS1 game window</li>
 * </ul>
 *
 * Usage:
 * 
 * <pre>
 * ShapevilleHomepage homepage = new ShapevilleHomepage();
 * KS1GameWindow ks1Window = new KS1GameWindow(homepage);
 * new Task2Window(ks1Window, homepage).setVisible(true);
 * </pre>
 */
public class Task2Window extends JFrame {
    private final KS1GameWindow ks1Window;
    private final ShapevilleHomepage mainPage;
    private JLabel instructionLabel;
    private JTextField angleField;
    private JButton submitButton;
    private JLabel resultLabel;
    private JLabel angleTypeLabel;
    private JLabel angleImageLabel;
    private int attempts = 0;
    private int currentAngle;
    private String correctAngleType;
    private int score = 0;
    private JLabel scoreLabel;
    private Set<String> identifiedAngles = new HashSet<>();

    // Angle types and corresponding image paths
    private static final String[] ANGLE_TYPES = { "acute", "right", "obtuse", "straight", "reflex" };
    private static final String[] ANGLE_IMAGES = {
            "resources/angles/acute_angle.jpg",
            "resources/angles/right_angle.jpg",
            "resources/angles/obtuse_angle.jpg",
            "resources/angles/straight_angle.jpg",
            "resources/angles/reflex_angle.jpg"
    };

    /**
     * Constructs a Task2Window for the angle identification challenge.
     *
     * @param ks1Window the parent KS1 game window
     * @param mainPage  the main Shapeville homepage
     */
    public Task2Window(KS1GameWindow ks1Window, ShapevilleHomepage mainPage) {
        this.ks1Window = ks1Window;
        this.mainPage = mainPage;
        setTitle("KS1 - Task 2: Identification of Angle Types");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Create top panel
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.WHITE);
        topPanel.setPreferredSize(new Dimension(900, 60));

        // Create title label
        JLabel titleLabel = new JLabel("Angle Identification Challenge!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        topPanel.add(titleLabel);

        // Create score label
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(Color.BLACK);
        topPanel.add(scoreLabel);

        // Create angle input area
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        instructionLabel = new JLabel("Enter an angle (10° to 350°, multiples of 10°):");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(instructionLabel);

        angleField = new JTextField(10);
        angleField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(angleField);

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setBackground(new Color(230, 230, 230));
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitAngle();
            }
        });
        inputPanel.add(submitButton);

        // Create result display label
        resultLabel = new JLabel();
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setForeground(Color.BLACK);

        // Create angle type label
        angleTypeLabel = new JLabel();
        angleTypeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        angleTypeLabel.setForeground(Color.BLACK);

        // Create angle image label
        angleImageLabel = new JLabel();
        angleImageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainPanel.add(inputPanel);
        mainPanel.add(resultLabel);
        mainPanel.add(angleTypeLabel);
        mainPanel.add(angleImageLabel);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        JButton homeButton = createHomeButton();
        buttonPanel.add(homeButton);

        // Add panels to window
        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Handles the angle submission, validates input, and prompts for angle type
     * identification.
     */
    private void submitAngle() {
        try {
            currentAngle = Integer.parseInt(angleField.getText());
            if (currentAngle <= 0 || currentAngle >= 360 || currentAngle % 10 != 0) {
                resultLabel.setText("Please enter a valid angle (10° to 350°, multiples of 10°).");
                resultLabel.setForeground(Color.RED);
                return;
            }

            correctAngleType = getAngleType(currentAngle);
            if (identifiedAngles.contains(correctAngleType)) {
                resultLabel.setText("You have already identified this type of angle.");
                resultLabel.setForeground(Color.RED);
                return;
            }

            displayAngleImage(correctAngleType);
            attempts = 0; // Reset attempt count
            promptForAngleType();
        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter a valid number.");
            resultLabel.setForeground(Color.RED);
        }
    }

    /**
     * Prompts the user to identify the type of angle.
     */
    private void promptForAngleType() {
        String userAnswer = JOptionPane.showInputDialog(this,
                "Identify the type of angle (acute, right, obtuse, straight, reflex):");
        checkAngleType(userAnswer);
    }

    /**
     * Checks the user's answer for the angle type, updates score and feedback, and
     * handles completion.
     *
     * @param userAnswer the user's input for angle type
     */
    private void checkAngleType(String userAnswer) {
        if (userAnswer == null) { // User cancelled input
            return;
        }

        attempts++;
        if (userAnswer.equalsIgnoreCase(correctAngleType)) {
            int points = 3 - attempts;
            score += Math.max(1, points); // At least 1 point
            scoreLabel.setText("Score: " + score);

            resultLabel.setText("Correct! Great job! (+" + points + " points)");
            resultLabel.setForeground(Color.GREEN);
            angleTypeLabel.setText("Correct Angle Type: " + correctAngleType);
            angleTypeLabel.setForeground(Color.GREEN);

            identifiedAngles.add(correctAngleType);
            if (identifiedAngles.size() == ANGLE_TYPES.length) {
                mainPage.updateScore(score);
                mainPage.updateProgress(mainPage.getProgress() + 10); // Assume 10% progress per task
                JOptionPane.showMessageDialog(this, "Congratulations! You have identified all types of angles.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                ks1Window.setVisible(true);
                dispose();
            }
        } else {
            if (attempts >= 3) {
                resultLabel.setText("Wrong! The correct angle type is: " + correctAngleType);
                resultLabel.setForeground(Color.RED);
                angleTypeLabel.setText("Correct Angle Type: " + correctAngleType);
                angleTypeLabel.setForeground(Color.RED);
            } else {
                resultLabel.setText("Try again! You have " + (3 - attempts) + " attempts left.");
                resultLabel.setForeground(Color.RED);
                promptForAngleType(); // Prompt user again
            }
        }
    }

    /**
     * Returns the angle type string based on the angle value.
     *
     * @param angle the angle in degrees
     * @return the angle type ("acute", "right", "obtuse", "straight", "reflex")
     */
    private String getAngleType(int angle) {
        if (angle < 90) {
            return "acute";
        } else if (angle == 90) {
            return "right";
        } else if (angle < 180) {
            return "obtuse";
        } else if (angle == 180) {
            return "straight";
        } else {
            return "reflex";
        }
    }

    /**
     * Displays the image corresponding to the given angle type.
     *
     * @param angleType the angle type string
     */
    private void displayAngleImage(String angleType) {
        int index = -1;
        for (int i = 0; i < ANGLE_TYPES.length; i++) {
            if (ANGLE_TYPES[i].equals(angleType)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            ImageIcon icon = new ImageIcon(ANGLE_IMAGES[index]);
            angleImageLabel.setIcon(icon);
        }
    }

    /**
     * Creates the Home button, which returns to the main page and updates score and
     * progress.
     *
     * @return the Home button
     */
    private JButton createHomeButton() {
        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(new Color(220, 220, 220));
        homeButton.setForeground(Color.BLACK);
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainPage.updateScore(score);
                mainPage.updateProgress(mainPage.getProgress() + 10); // Assume 10% progress per task
                ks1Window.setVisible(true);
                dispose();
            }
        });
        return homeButton;
    }

    /**
     * Gets the current score for this task session.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Main method for testing the Task2Window independently.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ShapevilleHomepage homepage = new ShapevilleHomepage();
            KS1GameWindow ks1Window = new KS1GameWindow(homepage);
            new Task2Window(ks1Window, homepage).setVisible(true);
        });
    }
}