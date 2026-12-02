package application;

import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App {
  public static void main(String[] args) {
    WebFacade webFacade = new WebFacade();

    try {
      System.out.println(webFacade.getAttributeValueFromJson("https://api.chucknorris.io/jokes/random", "chuck"));
      System.out.println(webFacade.getAttributeValueFromJson("https://api.fxratesapi.com/latest", "currency"));
    } catch (Exception e) {
      System.out.println("error: " + e + "\n" + Arrays.toString(e.getStackTrace()));
    }
  }
}
