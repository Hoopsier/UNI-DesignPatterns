package application;

/** Users never talk to each other directly; the mediator routes messages. */
public interface ChatMediator {
  void registerUser(ChatUser user);

  void sendMessage(ChatUser sender, String recipientUsername, String text);
}
