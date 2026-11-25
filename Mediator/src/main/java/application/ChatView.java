package application;

import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

/** Chat screen for one user at a time. */
public class ChatView extends BorderPane {
  private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

  private final Map<String, ChatUser> users = new LinkedHashMap<>();
  private final ComboBox<String> currentUserBox = new ComboBox<>();
  private final ComboBox<String> recipientBox = new ComboBox<>();
  private final TextArea transcript = new TextArea();
  private final TextField messageField = new TextField();
  private final Button sendButton = new Button("Send");
  private ChatUser activeUser;

  public ChatView(List<ChatUser> users) {
    for (ChatUser user : users) {
      this.users.put(user.getUsername(), user);
    }
    currentUserBox.getItems().setAll(this.users.keySet());

    HBox header = new HBox(12, currentUserBox);
    header.setAlignment(Pos.CENTER_LEFT);

    transcript.setEditable(false);
    transcript.setWrapText(true);
    transcript.setPromptText("No messages yet. Send one to start the conversation.");

    recipientBox.setPromptText("Recipient");
    messageField.setPromptText("Type a message...");
    HBox.setHgrow(messageField, Priority.ALWAYS);
    HBox composer = new HBox(10, new Label("To"), recipientBox, messageField, sendButton);

    setPadding(new Insets(16));
    setTop(header);
    setCenter(transcript);
    setBottom(composer);

    currentUserBox.valueProperty().addListener((observable, oldName, newName) -> {
      if (newName != null) {
        switchUser(this.users.get(newName));
      }
    });
    sendButton.disableProperty().bind(
        messageField.textProperty().isEmpty().or(recipientBox.valueProperty().isNull()));
    sendButton.setOnAction(event -> sendMessage());
    currentUserBox.getSelectionModel().selectFirst();
  }

  private void switchUser(ChatUser user) {
    activeUser = user;
    recipientBox.getItems().setAll(users.keySet().stream()
        .filter(name -> !name.equals(user.getUsername()))
        .toList());
    recipientBox.getSelectionModel().clearSelection();
    renderTranscript();
  }

  private void sendMessage() {
    if (activeUser == null || recipientBox.getValue() == null || messageField.getText().isBlank()) {
      return;
    }
    activeUser.sendMessage(recipientBox.getValue(), messageField.getText());
    messageField.clear();
    renderTranscript();
  }

  private void renderTranscript() {
    transcript.clear();
    for (ChatMessage message : activeUser.getMessages()) {
      if (!transcript.getText().isEmpty()) {
        transcript.appendText("\n");
      }
      String direction = message.sender().equals(activeUser.getUsername()) ? "sent" : "received";
      transcript.appendText(String.format("%s → %s   %s   [%s]%n%s%n",
          message.sender(), message.recipient(),
          message.sentAt().format(TIME_FORMAT), direction, message.text()));
    }
    Platform.runLater(() -> transcript.setScrollTop(Double.MAX_VALUE));
  }
}
