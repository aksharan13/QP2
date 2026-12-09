import java.util.Random;
/**
 * stores each question individually, shuffles them, and checls
 * the answers
 *
 * @author (Akshara N)
 * @version (12/09/2026)
 */
/**
 * As required, this is the comment that confirms the first
 * pillar of OOP, Encapsulation
 * private instance variables prevent other classes from accessing
 * or modifying another question.
 * public methods -> access modifiers to this information
 */
public class Question
{
    private String question;
    private String[] choices;
    private int correctAnswer;
    /**
     * @param question the text of the question
     * @param choices the array of possible answers
     * @param correctAnswer -> index of the correct answer
     */
    public Question(String question, String[] choices,
                    int correctAnswer)
    {
        this.question = question;
        this.choices = choices;
        this.correctAnswer = correctAnswer;
    }
    public String getQuestion()
    {
        return question;
    }
    public String[] getChoices()
    {
        return choices;
    }
    public boolean checkAnswer(int answer)
    {
        return answer == correctAnswer;
    }
    // shuffles question order using Random class
    public void shuffleChoices()
    {
        Random random = new Random();
        for (int i = choices.length - 1; i > 0; i--)
        {
            int j = random.nextInt(i + 1);
            String temp = choices[i];
            choices[i] = choices[j];
            choices[j] = temp;
            // update the correct answer's position
            if (correctAnswer == i)
            {
                correctAnswer = j;
            }
            else if (correctAnswer == j)
            {
                correctAnswer = i;
            }
        }
    }
}
