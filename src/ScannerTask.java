import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;

public class ScannerTask implements Runnable {

    private final String target;
    private final String payload;

    public ScannerTask(String target, String payload) {

        this.target = target;
        this.payload = payload;
    }

    @Override
    public void run() {

        try {

            String fullUrl = target + payload;

            System.out.println("\n[TESTING] " + fullUrl);

            URL url = new URL(fullUrl);

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            // Timeout settings
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int responseCode = connection.getResponseCode();

            System.out.println("[HTTP RESPONSE] " + responseCode);

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()
                            )
                    );

            StringBuilder response =
                    new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {

                response.append(line);
            }

            reader.close();

            analyzeResponse(fullUrl, response.toString());

        }

        // Host unreachable
        catch (UnknownHostException e) {

            String error =
                    "[TARGET UNREACHABLE] Host not found.";

            System.out.println(error);

            LoggerUtil.log(error);
        }

        // Connection refused
        catch (ConnectException e) {

            String error =
                    "[TARGET UNREACHABLE] Connection refused.";

            System.out.println(error);

            LoggerUtil.log(error);
        }

        // Timeout
        catch (SocketTimeoutException e) {

            String error =
                    "[TIMEOUT] Target took too long to respond.";

            System.out.println(error);

            LoggerUtil.log(error);
        }

        // Other errors
        catch (Exception e) {

            String error =
                    "[ERROR] " + e.getMessage();

            System.out.println(error);

            LoggerUtil.log(error);
        }
    }

    private void analyzeResponse(String url,
                                 String response) {

        String[] indicators = {

                "sql syntax",
                "mysql",
                "syntax error",
                "warning",
                "odbc",
                "native client",
                "unclosed quotation mark",
                "pdoexception",
                "sqlite exception"
        };

        for (String indicator : indicators) {

            if (response.toLowerCase()
                    .contains(indicator)) {

                String result =
                        "[VULNERABLE] "
                        + url
                        + " | Indicator: "
                        + indicator;

                System.out.println(result);

                LoggerUtil.log(result);

                ReportGenerator.save(result);

                return;
            }
        }

        String safe = "[SAFE] " + url;

        System.out.println(safe);

        LoggerUtil.log(safe);
    }
}