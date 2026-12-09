/**
 * Class for the daily observational data inputted by the user, 
 * and later stored
 *
 * @author (Akshara Nair)
 * @version (12/09/2026)
 */
public class DailyEntry
{
    private String date;
    private int newsMinutes;
    private int researchMinutes;
    private int articlesRead;
    private String newsSource;
    private int confidence;
    private int quizScore;
    public DailyEntry(String date, int newsMinutes,
        int researchMinutes, int articlesRead,
        String newsSource, int confidence, int quizScore)
    {
        this.date = date;
        this.newsMinutes = newsMinutes;
        this.researchMinutes = researchMinutes;
        this.articlesRead = articlesRead;
        this.newsSource = newsSource;
        this.confidence = confidence;
        this.quizScore = quizScore;
    }
    public String getDate()
    {
        return date;
    }
    public int getNewsMinutes()
    {
        return newsMinutes;
    }
    public int getResearchMinutes()
    {
        return researchMinutes;
    }
    public int getArticlesRead()
    {
        return articlesRead;
    }
    public String getNewsSource()
    {
        return newsSource;
    }
    public int getConfidence()
    {
        return confidence;
    }
    public int getQuizScore()
    {
        return quizScore;
    }
}
