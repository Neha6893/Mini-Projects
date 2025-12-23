import java.util.Scanner;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.json.JSONObject;

public class CurrencyConverter {

    public static double getExchangeRate(String base, String target) {
        try {
            String urlStr = "https://open.er-api.com/v6/latest/" + base;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());

            if (!json.getString("result").equals("success")) {
                throw new RuntimeException("API error: " + json.toString());
            }

            JSONObject rates = json.getJSONObject("rates");
            return rates.getDouble(target);

        } catch (Exception e) {
            System.out.println("Somthing went wrong");
            return -1;
        }
    }

    public static void main(String[] args) {
		System.out.println("----------------------------------------------------------------------");
		System.out.println("\t\t\tCURRENCY CONVERTER");
		System.out.println("----------------------------------------------------------------------");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base currency (e.g., USD, INR, EUR): ");
        String baseCurrency = sc.nextLine().toUpperCase();

        System.out.print("Enter target currency (e.g., USD, INR, EUR): ");
        String targetCurrency = sc.nextLine().toUpperCase();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        double rate = getExchangeRate(baseCurrency, targetCurrency);

        if (rate != -1) {
            double converted = amount * rate;
            System.out.printf("\n %f %s = %f %s\n",
                    amount, baseCurrency, converted, targetCurrency);
        }

        sc.close();
    }
}


//how to run
//Go command Line:
//javac -cp .;json-20250517.jar CurrencyConverter.java
//java -cp .;json-20250517.jar CurrencyConverter