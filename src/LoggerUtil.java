import java.io.FileWriter;
import java.io.IOException;

public class LoggerUtil 
{
    public static synchronized void log(String message) 
    {
        try (FileWriter writer =
            new FileWriter("scanner.log", true)) 
        {
            writer.write(message + "\n");

        } 
        
        catch (IOException e) 
        {

            e.printStackTrace();
        }
    }
}