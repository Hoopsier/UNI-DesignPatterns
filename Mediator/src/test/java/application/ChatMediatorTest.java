package application;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class ChatMediatorTest {
  private final ChatMediator mediator = new ChatMediatorImpl();
  private final ChatUser alice = new ChatUser("Alice");
  private final ChatUser bob = new ChatUser("Bob");

  private void registerUsers() {
    mediator.registerUser(alice);
    mediator.registerUser(bob);
  }

  @Test
  public void routesMessagesToBothParticipants() {
    registerUsers();

    alice.sendMessage("Bob", "Hello Bob");

    assertEquals(1, alice.getMessages().size());
    assertEquals(1, bob.getMessages().size());

    ChatMessage delivered = bob.getMessages().get(0);
    assertEquals("Alice", delivered.sender());
    assertEquals("Bob", delivered.recipient());
    assertEquals("Hello Bob", delivered.text());
  }

  @Test
  public void rejectsUnknownRecipients() {
    registerUsers();

    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
        () -> alice.sendMessage("Charlie", "Hello?"));

    assertEquals("Unknown recipient: Charlie", exception.getMessage());
  }

  @Test
  public void rejectsBlankMessages() {
    registerUsers();

    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
        () -> alice.sendMessage("Bob", "   "));

    assertEquals("Message cannot be empty.", exception.getMessage());
  }

  @Test
  public void rejectsDuplicateUsernames() {
    mediator.registerUser(alice);

    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
        () -> mediator.registerUser(new ChatUser("Alice")));

    assertEquals("Username already in use: Alice", exception.getMessage());
  }
}
