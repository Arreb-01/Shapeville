import java.io.*;

/**
 * ScoreManager handles loading, saving, and updating the player's total score.
 * <p>
 * The score is persisted in a local file and can be retrieved or updated as
 * needed.
 * </p>
 */
public class ScoreManager {
    /** The filename for saving the score */
    private static final String SCORE_FILE = "player_score.txt";
    /** The player's total score */
    private int totalScore;

    /**
     * Constructs a ScoreManager and loads the score from file.
     */
    public ScoreManager() {
        loadScore();
    }

    /**
     * Loads the score from the file.
     * If the file does not exist or is invalid, the score is set to 0.
     */
    private void loadScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SCORE_FILE))) {
            String line = reader.readLine();
            if (line != null) {
                totalScore = Integer.parseInt(line);
            }
        } catch (IOException | NumberFormatException e) {
            totalScore = 0;
        }
    }

    /**
     * Saves the current score to the file.
     */
    private void saveScore() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SCORE_FILE))) {
            writer.write(String.valueOf(totalScore));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates the total score by adding the specified score and saves it.
     *
     * @param score the score to add
     */
    public void updateScore(int score) {
        totalScore += score;
        saveScore();
    }

    /**
     * Gets the player's total score.
     *
     * @return the total score
     */
    public int getTotalScore() {
        return totalScore;
    }
}