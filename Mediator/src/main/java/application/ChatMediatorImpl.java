package application;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Mediator that mediates the messages from user to user,
 * so that the UI elements can skip the step of doing it directly.
 * Reduces coupling, and can be extended modularly.
 */
public class ChatMediatorImpl implements ChatMediator {
  private final Map<String, ChatUser> users = new LinkedHashMap<>();

  @Override
  public void registerUser(ChatUser user) {
    users.put(user.getUsername(), user);
    user.setMediator(this);
  }

  @Override
  public void sendMessage(ChatUser sender, String recipientUsername, String text) {
    ChatUser recipient = users.get(recipientUsername);
    ChatMessage message = new ChatMessage(
        sender.getUsername(), recipient.getUsername(), text.strip(), LocalDateTime.now());
    sender.deliver(message);
    recipient.deliver(message);
  }
}
