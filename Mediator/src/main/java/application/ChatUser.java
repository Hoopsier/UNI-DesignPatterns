package application;

import java.util.ArrayList;
import java.util.List;

/** A chat participant; it only knows the mediator, never the other users. */
public class ChatUser {
  private final String username;
  private final List<ChatMessage> messages = new ArrayList<>();
  private ChatMediator mediator;

  public ChatUser(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }

  void setMediator(ChatMediator mediator) {
    this.mediator = mediator;
  }

  public void sendMessage(String recipientUsername, String text) {
    mediator.sendMessage(this, recipientUsername, text);
  }

  void deliver(ChatMessage message) {
    messages.add(message);
  }

  public List<ChatMessage> getMessages() {
    return List.copyOf(messages);
  }
}
