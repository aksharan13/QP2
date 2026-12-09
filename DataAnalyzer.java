import java.util.ArrayList;
/**
 * Write a description of class DataAnalyzer here.
 *
 * @author (Akshara)
 * @version (12/09/2026)
 */
/** The second pillar of OOP is abstraction. The DataAnalyzer class
 * hides the implementation of all the calculations behind the methods
 * that other classes can call w/o knowing how the calculations are
 * actually performed.
 */

public class DataAnalyzer
{
    private ArrayList<DailyEntry> entries;
    /**
     * constructs DataAnalyzer object using data entries
     * @param entries the Arraylist containing daily data obersvations
     */
    public DataAnalyzer(ArrayList<DailyEntry> entries)
    {
        this.entries = entries;
    }
    // checks if the quiz score is in the range of 0-5 (range)
    public boolean validScore(DailyEntry entry)
    {
        return entry.getQuizScore() >= 0 &&
               entry.getQuizScore() <= 5;
    }
    // checks whether an observation is within the control group
    public boolean isControl(DailyEntry entry)
    {
        return entry.getNewsMinutes() == 0 &&
               entry.getResearchMinutes() == 0 &&
               validScore(entry);
    }
    /**
     * how i calculated the control: 
     * Leeper, T.J. (2020) “Raising the floor or closing the gap? How media choice and media content 
     * impact political knowledge,” Political Communication, 37(5), pp. 719–740.
     * Available at: https://doi.org/10.1080/10584609.2020.1753866.
     */
    // Calculates the average control quiz score
    public double controlAverage()
    {
        double total = 0;
        int count = 0;
        for (DailyEntry entry : entries)
        {
            if (isControl(entry))
            {
                total += entry.getQuizScore();
                count++;
            }
        }
        if (count == 0)
        {
            return Double.NaN; //returns NaN (Not a Number) when no control is available
        }
        return total / count;
    }
    // counts the number of valid control observations
    public int controlCount()
    {
        int count = 0;
        for (DailyEntry entry : entries)
        {
            if (isControl(entry))
            {
                count++;
            }
        }
        return count;
    }
    // independant variable (x axis)
    public int getValue(DailyEntry entry, String variable)
    {
    if (variable.equals("News Minutes"))
    {
        return entry.getNewsMinutes();
    }
    else if (variable.equals("Research Minutes"))
    {
        return entry.getResearchMinutes();
    }
    else if (variable.equals("Articles Read"))
    {
        return entry.getArticlesRead();
    }
    else if (variable.equals("Confidence"))
    {
        return entry.getConfidence();
    }
    else
    {
        return -1;
    }
    }
    // checks whether the independent variable is valid between 1 and 10
    public boolean validValue(DailyEntry entry,
                              String variable)
    {
        int value = getValue(entry, variable);
        if (variable.equals("Confidence"))
        {
            return value >= 1 && value <= 10;
        }
        return value >= 0;
    }
    // counts valid observations for a graph
    public int observationCount(String variable)
    {
        int count = 0;
        for (DailyEntry entry : entries)
        {
            if (validValue(entry, variable) &&
                validScore(entry))
            {
                count++;
            }
        }
        return count;
    }
    // Finds the largest x value for a graph
    public int maximum(String variable)
    {
        int max = 0;

        for (DailyEntry entry : entries)
        {
            if (validValue(entry, variable) &&
                validScore(entry))
            {
                int value = getValue(entry, variable);

                if (value > max)
                {
                    max = value;
                }
            }
        }

        if (variable.equals("Confidence"))
        {
            return 10;
        }

        // Round up to a multiple of five
        return Math.max(5,
            (int) Math.ceil(max / 5.0) * 5);
    }
}
