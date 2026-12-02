package application;

import java.io.IOException;
import org.json.simple.parser.ParseException;

public class WebFacade {

  public String getAttributeValueFromJson(String urlString, String attributeName)
      throws IOException, IllegalArgumentException, ParseException {
    String result = "";
    switch (attributeName) {
      case "chuck":
        result = new JokeClient().getRandomJoke(urlString);
        break;
      case "currency":
        result = new CurrencyClient().getCurrencyConversions(urlString);
        break;
      default:
        break;
    }

    return result;
  }
}
