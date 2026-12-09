import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
/**
 * @author (Akshara Nair)
 * @date (12/8/2026)
 */

public class GlobalAwarenessTracker
{
    private ArrayList<DailyEntry> entries;
    private QuestionBank bank;
    private DataAnalyzer analyzer;
    private JFrame frame;
    private JTextField dateField;
    private JTextField newsField;
    private JTextField researchField;
    private JTextField articlesField;
    private JComboBox<String> sourceBox;
    private JSlider confidenceSlider;
    private JCheckBox confidenceNA;
    private JLabel result;

    public static void main(String[] args)
    {
        new GlobalAwarenessTracker();
    }
    /**
     * constructs the GlobalAwarenessTracker object
     */
    public GlobalAwarenessTracker()
    {
        entries = new ArrayList<DailyEntry>();
        bank = new QuestionBank();
        analyzer = new DataAnalyzer(entries);

        loadData();
        createGUI();
    }

    /**
     * Scanner class for the data CSV file
     */
    public void loadData()
    {
        try
        {
            Scanner input = new Scanner(new File("data.csv"));

            if (input.hasNextLine())
            {
                input.nextLine();
            }

            while (input.hasNextLine())
            {
                String[] data = input.nextLine().split(",", -1);

                if (data.length >= 7)
                {
                    DailyEntry entry = new DailyEntry(
                        data[0],
                        parseValue(data[1]),
                        parseValue(data[2]),
                        parseValue(data[3]),
                        data[4],
                        parseValue(data[5]),
                        parseValue(data[6])
                    );

                    entries.add(entry);
                }
            }

            input.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found.");
        }
        catch (NumberFormatException e)
        {
            System.out.println("Invalid data in file.");
        }
    }

    /**
     * @param String converted
     * @return -1 means value is missing
     * @throws Exception if value is not an integer
     */
    public int parseValue(String value)
    {
        value = value.trim();

        if (value.equalsIgnoreCase("N/A") || value.isEmpty())
        {
            return -1;
        }

        return Integer.parseInt(value);
    }

    // creates the GUI for users to interact with
    public void createGUI()
    {
        frame = new JFrame("Global Awareness Tracker");
        frame.setSize(650, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(9, 2));

        dateField = new JTextField();
        newsField = new JTextField();
        researchField = new JTextField();
        articlesField = new JTextField();

        String[] sources = {
            "Reuters", "CSIS", "NYT",
            "Washington Post", "CNN", "CNBC",
            "BBC", "Associated Press", "Foreign Affairs",
            "Foreign Policy", "The Economist",
            "Al Jazeera", "Other", "N/A"
        };

        sourceBox = new JComboBox<String>(sources);

        confidenceSlider = new JSlider(1, 10, 5);
        confidenceSlider.setMajorTickSpacing(1);
        confidenceSlider.setPaintTicks(true);
        confidenceSlider.setPaintLabels(true);

        confidenceNA = new JCheckBox("N/A");

        JButton quizButton = new JButton("Take Daily Quiz");
        JButton reportButton = new JButton("View Report");

        result = new JLabel(entries.size() + " entries loaded");

        frame.add(new JLabel("Date (MM/DD/YYYY):"));
        frame.add(dateField);

        frame.add(new JLabel("News Minutes:"));
        frame.add(newsField);

        frame.add(new JLabel("Research Minutes:"));
        frame.add(researchField);

        frame.add(new JLabel("Articles Read:"));
        frame.add(articlesField);

        frame.add(new JLabel("News Source:"));
        frame.add(sourceBox);

        frame.add(new JLabel("Confidence (1-10):"));
        frame.add(confidenceSlider);

        frame.add(new JLabel("Confidence unavailable:"));
        frame.add(confidenceNA);

        frame.add(quizButton);
        frame.add(reportButton);

        frame.add(new JLabel("Status:"));
        frame.add(result);

        // Lambda expressions
        quizButton.addActionListener(e -> takeQuiz());
        reportButton.addActionListener(e -> showReport());

        confidenceNA.addActionListener(e ->
            confidenceSlider.setEnabled(!confidenceNA.isSelected()));

        frame.setVisible(true);
    }

    // five-question quiz
    public void takeQuiz()
    {
        try
        {
            String date = dateField.getText().trim();
            int news = parseValue(newsField.getText());
            int research = parseValue(researchField.getText());
            int articles = parseValue(articlesField.getText());
            String source = (String) sourceBox.getSelectedItem();
            int confidence = confidenceSlider.getValue();

            if (confidenceNA.isSelected())
            {
                confidence = -1;
            }
            if (date.isEmpty() || date.contains(",") ||
                news < -1 || research < -1 || articles < -1)
            {
                result.setText("Invalid input.");
                return;
            }

            // cannot input data for the same day more than once
            for (DailyEntry entry : entries)
            {
                if (entry.getDate().equals(date))
                {
                    result.setText("Date already recorded.");
                    return;
                }
            }
            ArrayList<Question> quiz = bank.getRandomQuestions();
            int score = 0;
            for (Question question : quiz)
            {
                int answer = JOptionPane.showOptionDialog(
                    frame,
                    question.getQuestion(),
                    "Foreign Policy Quiz",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    question.getChoices(),
                    null
                );

                if (answer == -1)
                {
                    return;
                }
                if (question.checkAnswer(answer))
                {
                    score++;
                }
            }
            DailyEntry entry = new DailyEntry(
                date, news, research, articles,
                source, confidence, score
            );
            if (saveEntry(entry))
            {
                entries.add(entry);
                result.setText("Quiz Score: " + score + "/5");
                if (entries.size() >= 5)
                {
                    showReport();
                }
            }
        }
        catch (NumberFormatException e)
        {
            result.setText("Enter whole numbers or N/A.");
        }
    }
    // daves info to the CSV file
    public boolean saveEntry(DailyEntry entry)
    {
        try
        {
            File file = new File("data.csv");
            boolean newFile = !file.exists() || file.length() == 0;
            PrintWriter writer = new PrintWriter(
                new FileWriter(file, true));
            if (newFile)
            {
                writer.println(
                    "Date,News Minutes,Research Minutes," +
                    "Articles Read,News Source,Confidence,Quiz Score"
                );
            }
            writer.println(
                entry.getDate() + "," +
                entry.getNewsMinutes() + "," +
                entry.getResearchMinutes() + "," +
                entry.getArticlesRead() + "," +
                entry.getNewsSource() + "," +
                entry.getConfidence() + "," +
                entry.getQuizScore()
            );
            writer.close();
            return !writer.checkError();
        }
        catch (IOException e)
        {
            result.setText("Unable to save data.");
            return false;
        }
    }
    // Opens the graphical report
    public void showReport()
    {
        new ReportWindow(entries, analyzer);
    }
}
