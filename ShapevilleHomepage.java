import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

/**
 * The main homepage window of Shapeville, responsible for displaying the main
 * menu, progress, and score.
 * <p>
 * This window contains game level selection, a learning progress bar, current
 * score display, and session control buttons.
 * Users can enter different game levels, view their current learning progress
 * and score, and end the session from this page.
 * </p>
 */
public class ShapevilleHomepage extends JFrame {
    /**
     * Window width (pixels)
     */
    private static final int WIDTH = 900;
    /**
     * Window height (pixels)
     */
    private static final int HEIGHT = 700;
    /**
     * Filename for saving the score
     */
    private static final String SCORE_FILE = "player_score.txt";

    /**
     * Current score
     */
    private int currentScore = loadScore();
    /**
     * Current progress (0-100)
     */
    private int progress = 0;

    /**
     * Constructor. Initializes the homepage window,
     * sets window properties, and adds all functional panels.
     */
    public ShapevilleHomepage() {
        // Set basic window properties
        setTitle("Shapeville - Geometry Learning Adventure");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create and add components
        add(createHeaderPanel(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        // Display the window
        setVisible(true);
    }

    /**
     * Creates the top header panel.
     *
     * @return the header panel (JPanel)
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(119, 181, 254)); // Light blue background
        headerPanel.setPreferredSize(new Dimension(WIDTH, 100));

        JLabel titleLabel = new JLabel("Shapeville");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(Color.WHITE);

        headerPanel.add(titleLabel);
        return headerPanel;
    }

    /**
     * Creates the main content panel, including welcome message, level selection,
     * progress bar, and score display.
     *
     * @return the main content panel (JPanel)
     */
    private JPanel createMainPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add welcome message
        JLabel welcomeLabel = new JLabel("Welcome to Shapeville!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(welcomeLabel);

        mainPanel.add(Box.createVerticalStrut(20));

        // Add game level information
        JLabel levelLabel = new JLabel("Select your game level:");
        levelLabel.setFont(new Font("Arial", Font.BOLD, 18));
        levelLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(levelLabel);

        mainPanel.add(Box.createVerticalStrut(10));

        // Create level button panel
        JPanel levelPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        levelPanel.setBackground(Color.WHITE);

        JButton ks1Button = createLevelButton("KS1 - Basic Shapes", new Color(255, 192, 203), "KS1");
        JButton ks2Button = createLevelButton("KS2 - Area Calculation", new Color(173, 216, 230), "KS2");
        JButton extra1Button = createLevelButton("Extra Task 1", new Color(255, 218, 185), "EXTRA1");
        JButton extra2Button = createLevelButton("Extra Task 2", new Color(152, 251, 152), "EXTRA2");

        levelPanel.add(ks1Button);
        levelPanel.add(ks2Button);
        levelPanel.add(extra1Button);
        levelPanel.add(extra2Button);

        mainPanel.add(levelPanel);

        mainPanel.add(Box.createVerticalStrut(30));

        // Add progress information
        JLabel progressLabel = new JLabel("Learning Progress:");
        progressLabel.setFont(new Font("Arial", Font.BOLD, 18));
        progressLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(progressLabel);

        mainPanel.add(Box.createVerticalStrut(10));

        // Create progress bar
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(progress);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Arial", Font.PLAIN, 14));
        progressBar.setForeground(new Color(119, 181, 254));
        progressBar.setPreferredSize(new Dimension(WIDTH - 100, 30));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(progressBar);

        mainPanel.add(Box.createVerticalStrut(10));

        // Display current score
        JLabel scoreLabel = new JLabel("Current Score: " + currentScore);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setForeground(new Color(50, 50, 50));
        mainPanel.add(scoreLabel);

        return mainPanel;
    }

    /**
     * Creates a level selection button.
     *
     * @param text            the button text
     * @param backgroundColor the button background color
     * @param gameType        the game type identifier
     * @return the level selection button (JButton)
     */
    private JButton createLevelButton(String text, Color backgroundColor, String gameType) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(backgroundColor);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(150, 80));
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ShapevilleHomepage.this.setVisible(false);
                switch (gameType) {
                    case "KS1":
                        new KS1GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    case "KS2":
                        new KS2GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    case "EXTRA1":
                        new Extra1GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                    case "EXTRA2":
                        new Extra2GameWindow(ShapevilleHomepage.this).setVisible(true);
                        break;
                }
            }
        });
        return button;
    }

    /**
     * Creates the bottom button panel, including "Home" and "End session" buttons.
     *
     * @return the button panel (JPanel)
     */
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setPreferredSize(new Dimension(WIDTH, 80));

        JButton homeButton = new JButton("Home");
        homeButton.setFont(new Font("Arial", Font.BOLD, 16));
        homeButton.setBackground(new Color(220, 220, 220));
        homeButton.setForeground(Color.BLACK);
        homeButton.setFocusPainted(false);
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Already on the home page, no additional action needed
                JOptionPane.showMessageDialog(ShapevilleHomepage.this,
                        "You are already on the home page!",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton endSessionButton = new JButton("End session");
        endSessionButton.setFont(new Font("Arial", Font.BOLD, 16));
        endSessionButton.setBackground(new Color(255, 99, 71));
        endSessionButton.setForeground(Color.WHITE);
        endSessionButton.setFocusPainted(false);
        endSessionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveScore();
                JOptionPane.showMessageDialog(ShapevilleHomepage.this,
                        "You earned " + currentScore + " points in this session. Goodbye!",
                        "Session End",
                        JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }
        });

        buttonPanel.add(homeButton);
        buttonPanel.add(Box.createHorizontalStrut(50));
        buttonPanel.add(endSessionButton);

        return buttonPanel;
    }

    /**
     * Updates the current score and refreshes the score display label.
     *
     * @param newScore the score to add
     */
    public void updateScore(int newScore) {
        this.currentScore += newScore;
        saveScore();
        // 更新得分标签
        JLabel scoreLabel = (JLabel) ((JPanel) getContentPane().getComponent(1)).getComponent(8);
        scoreLabel.setText("Current Score: " + currentScore);
    }

    /**
     * Updates the learning progress and refreshes the progress bar display.
     *
     * @param newProgress the new progress (0-100)
     */
    public void updateProgress(int newProgress) {
        this.progress = newProgress;
        // 更新进度条
        JProgressBar progressBar = (JProgressBar) ((JPanel) getContentPane().getComponent(1)).getComponent(7);
        progressBar.setValue(progress);
    }

    /**
     * Gets the current learning progress.
     *
     * @return the current progress (0-100)
     */
    public int getProgress() {
        return progress;
    }

    /**
     * Loads the score from file.
     *
     * @return the score saved in the file, or 0 if reading fails
     */
    private int loadScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SCORE_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                return Integer.parseInt(line);
            }
        } catch (IOException | NumberFormatException e) {
            // 如果读取失败，返回0
        }
        return 0;
    }

    /**
     * Saves the current score to file.
     */
    private void saveScore() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SCORE_FILE))) {
            writer.write(String.valueOf(currentScore));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Main method, program entry point, launches the Shapeville homepage.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ShapevilleHomepage();
            }
        });
    }
}
