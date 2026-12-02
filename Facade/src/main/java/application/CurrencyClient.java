package application;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.simple.JSONObject; // add Maven dependency for JSON.simple
import org.json.simple.parser.JSONParser; // add Maven dependency for JSON.simple
import org.json.simple.parser.ParseException;

public class CurrencyClient {

  public String getCurrencyConversions(String url) throws IOException, IllegalArgumentException, ParseException {
    String jsonResult = getJsonFromApi(url); // "https://api.fxratesapi.com/latest"
    return extractCurrenciesFromJson(jsonResult);
  }

  public String getJsonFromApi(String apiUrl) throws IOException {
    URL url = new URL(apiUrl);
    HttpURLConnection con = (HttpURLConnection) url.openConnection();
    con.setRequestMethod("GET");

    try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
      String inputLine;
      StringBuilder content = new StringBuilder();
      while ((inputLine = in.readLine()) != null) {
        content.append(inputLine);
      }
      return content.toString();
    } finally {
      con.disconnect();
    }
  }

  public String extractCurrenciesFromJson(String json) throws IllegalArgumentException, ParseException {
    JSONParser parser = new JSONParser();
    JSONObject jsonObject = (JSONObject) parser.parse(json);
    return jsonObject.get("rates").toString();
  }

  // public static void main(String[] args) {
  // JokeClient client = new JokeClient();
  // try {
  // String jokeText = client.getRandomJoke();
  // System.out.println(jokeText);
  // } catch (Exception e) {
  // e.printStackTrace();
  // }
  // }
}
