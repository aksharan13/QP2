/**
 * I used the article titled "How to Use Labels" from Oracle
 * to learn how to use setForground and JLabel in order to create
 * colored labels to distinguish the data on the graphs.
 * 
 * I also used the article "Data Visualization: Best Practices" from 
 * Statistics Canada to learn how to use legends to distinguish the categories of the data on the
 * graphs
 * 
 * Finally, I was having trouble with positioning the legend
 * below the graphs to reduce the clutter on the user's screen
 * so I used the "Legends" article from Data Visualization Standards
 * to help me while coding.
 */
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
/**
 * ReportWindow Class to display the graph reports from the
 * Global Awareness Tracker
 *
 * @author (Akshara)
 * @version (12/08/2026)
 */
//The third pillar of OOP is Inheritance.
// ReportWindow inherits from JFrame, allowing it to reuse
// methods like setTitle() and setSize()
public class ReportWindow extends JFrame
{
    /**
     * constructs report window
     * @param entries the ArrayList containing daily recorded data
     * @param analyzer the DataAnalyzer used to calculate the final stats
     */
    public ReportWindow(ArrayList<DailyEntry> entries,
                        DataAnalyzer analyzer)
    {
        setTitle("My Global Awareness Tracker");
        setSize(1100, 850);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // main report heading
        JLabel title = new JLabel(
            "Foreign Policy Knowledge Analysis",
            SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // panel containing the four graphs
        JPanel graphs = new JPanel();
        graphs.setLayout(new GridLayout(2, 2, 10, 10));
        graphs.add(new GraphPanel(
            entries, analyzer, "News Minutes"));
        graphs.add(new GraphPanel(
            entries, analyzer, "Research Minutes"));
        graphs.add(new GraphPanel(
            entries, analyzer, "Articles Read"));
        graphs.add(new GraphPanel(
            entries, analyzer, "Confidence"));
        add(graphs, BorderLayout.CENTER);

        // Graph legend
        JPanel legend = new JPanel();
        JLabel observation = new JLabel(
            "Blue = Daily Observation");
        observation.setForeground(Color.BLUE);
        JLabel controlPoint = new JLabel(
            "Orange = Control Observation");
        controlPoint.setForeground(new Color(190, 110, 0));
        JLabel controlLine = new JLabel(
            "Red = Control Average");
        controlLine.setForeground(Color.RED);
        legend.add(observation);
        legend.add(controlPoint);
        legend.add(controlLine);
        // Display calculated control mean
        double control = analyzer.controlAverage();

        JLabel controlScore;
        if (Double.isNaN(control))
        {
            controlScore = new JLabel(
                "Control: No valid control days");
        }
        else
        {
            controlScore = new JLabel(
                "Control Mean: " +
                String.format("%.2f", control) +
                "/5 (n = " +
                analyzer.controlCount() + ")");
        }
        legend.add(controlScore);
        add(legend, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
