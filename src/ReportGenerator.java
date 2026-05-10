import java.io.FileWriter;
import java.io.IOException;

public class ReportGenerator 
{
    public static synchronized void save(String finding) 
    {
        try (FileWriter writer =
            new FileWriter("reports/report.txt", true)) 
        {
            writer.write(finding + "\n");

        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}