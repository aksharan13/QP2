import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
/**
 * @author (Akshara Nair)
 * @date (12/08/2026)
 */
public class GraphPanel extends JPanel
{
    private ArrayList<DailyEntry> entries;
    private DataAnalyzer analyzer;
    private String variable;
    public GraphPanel(ArrayList<DailyEntry> entries,
                      DataAnalyzer analyzer, String variable)
    {
        this.entries = entries;
        this.analyzer = analyzer;
        this.variable = variable;
        setBackground(Color.WHITE);
    }
    @Override
    // The fourth and final pillar of OOP is Polymorphism
    // overrides the inherited paintComponent() method
    // to provide the implementation of drawing custom scatterplots
    // instead of the default look of the graph panels
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        // determine the dimensions of the graphs
        int left = 55;
        int right = getWidth() - 30;
        int top = 60;
        int bottom = getHeight() - 60;

        int width = right - left;
        int height = bottom - top;
        if (width <= 0 || height <= 0)
        {
            return;
        }
        int maxX = Math.max(1, analyzer.maximum(variable));

        // graph title
        g.setColor(Color.BLACK);
        g.drawString(variable + " vs. Quiz Score", left, 25);

        // horizontal gridlines on the graph
        for (int i = 0; i <= 5; i++)
        {
            int y = bottom - (int)(i / 5.0 * height);

            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(left, y, right, y);

            g.setColor(Color.BLACK);
            g.drawString("" + i, left - 20, y + 4);
        }
        //vertical gridlines
        for (int i = 0; i <= 5; i++)
        {
            int x = left + (int)(i / 5.0 * width);

            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(x, top, x, bottom);

            g.setColor(Color.BLACK);
            g.drawString(
                String.format("%.1f", i / 5.0 * maxX),
                x - 10, bottom + 20);
        }
        // graphs' axes
        g.setColor(Color.BLACK);
        g.drawLine(left, top, left, bottom);
        g.drawLine(left, bottom, right, bottom);
        g.drawString(variable, left + width / 3, bottom + 40);
        g.drawString("Quiz Score", 5, top - 15);
        // calculating the average of the control group data
        double control = analyzer.controlAverage();
        if (!Double.isNaN(control))
        {
            int controlY = bottom -
                (int)(control / 5.0 * height);

            g.setColor(Color.RED);
            g.drawLine(left, controlY, right, controlY);
            g.drawString("Control: " +
                String.format("%.2f", control),
                left + 8, controlY - 7);
        }
        /**
         * counting the number of overlapping coordinates to 
         * increase the size of data points to represent overlapping
         * data pts.
         */
        HashMap<String, Integer> frequency = new HashMap<>();
        HashMap<String, Integer> controlFrequency = new HashMap<>();
        for (DailyEntry entry : entries)
        {
            if (analyzer.validValue(entry, variable)
                && analyzer.validScore(entry))
            {
                int value = analyzer.getValue(entry, variable);
                int score = entry.getQuizScore();
                String key = value + "," + score;
                if (frequency.containsKey(key))
                {
                    frequency.put(key, frequency.get(key) + 1);
                }
                else
                {
                    frequency.put(key, 1);
                }
                if (analyzer.isControl(entry))
                {
                    if (controlFrequency.containsKey(key))
                    {
                        controlFrequency.put(key,
                            controlFrequency.get(key) + 1);
                    }
                    else
                    {
                        controlFrequency.put(key, 1);
                    }
                }
            }
        }
        // track coordinates already drawn
        HashSet<String> drawn = new HashSet<>();
        // Plot data points
        for (DailyEntry entry : entries)
        {
            if (analyzer.validValue(entry, variable)
                && analyzer.validScore(entry))
            {
                int value = analyzer.getValue(entry, variable);
                int score = entry.getQuizScore();
                String key = value + "," + score;
                if (!drawn.contains(key))
                {
                    drawn.add(key);
                    int count = frequency.get(key);
                    // data is plotted counting pixels, calculating the percentage to plot on the graph
                    int x = left +
                        (int)((double)value / maxX * width);
                    int y = bottom -
                        (int)(score / 5.0 * height);
                    // increase circle size based off frequency
                    int size = (int)(8 * Math.sqrt(count));
                    // displaying the final observations in blue
                    g.setColor(Color.BLUE);
                    g.fillOval(x - size / 2, y - size / 2,
                               size, size);
                    // show the proportion of control observations
                    if (controlFrequency.containsKey(key))
                    {
                        int controls = controlFrequency.get(key);

                        int angle = (int)(360.0 * controls / count);

                        g.setColor(Color.ORANGE);
                        g.fillArc(x - size / 2, y - size / 2,
                                  size, size, 90, angle);
                    }
                    // label if there are repeated observations
                    if (count > 1)
                    {
                        g.setColor(Color.BLACK);
                        g.drawString("" + count,
                                     x + size / 2 + 3, y);
                    }
                }
            }
        }
    }
}
