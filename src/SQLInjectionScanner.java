import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SQLInjectionScanner {

    public static void main(String[] args) {

        // Correct Target URL
        String target =
        "http://127.0.0.1/dvwa/vulnerabilities/sqli/?id=";

        // Thread Pool
        ExecutorService executor =
        Executors.newFixedThreadPool(5);

        System.out.println("=================================");
        System.out.println(" SQL Injection Scanner Started");
        System.out.println("=================================");

        for (String payload : Payloads.payloadList) {

            executor.execute(
            new ScannerTask(target, payload));

            // Rate limiting
            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }

        System.out.println("=================================");
        System.out.println(" Scan Completed");
        System.out.println("=================================");

        try {

            Thread.sleep(5000);

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        executor.shutdown();
    }
}