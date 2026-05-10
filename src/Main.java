import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main 
{
    public static void main(String[] args) 
    {
        String target = "http://localhost/dvwa/vulnerabilities/sqli/?id=";

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (String payload : Payloads.payloadList) 
        {
            executor.execute(new ScannerTask(target, payload));

            try 
            {
                Thread.sleep(1000); // Rate limiting
            } 
            catch (InterruptedException e) 
            {
                e.printStackTrace();
            }
        }

        executor.shutdown();
    }
}