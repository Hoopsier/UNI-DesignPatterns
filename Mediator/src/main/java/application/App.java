package application;

import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
  @Override
  public void start(Stage primaryStage) {
    ChatMediator mediator = new ChatMediatorImpl();
    List<ChatUser> users = List.of(
        new ChatUser("Alice"),
        new ChatUser("Bob"),
        new ChatUser("Charlie"));
    users.forEach(mediator::registerUser);

    primaryStage.setTitle("Mediator Chat");
    primaryStage.setScene(new Scene(new ChatView(users), 720, 600));
    primaryStage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
