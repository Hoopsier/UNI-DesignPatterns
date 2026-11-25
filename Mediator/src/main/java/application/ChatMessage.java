package application;

import java.time.LocalDateTime;

/**
 * An immutable chat message routed by the {@link ChatMediator}.
 */
public record ChatMessage(String sender, String recipient, String text, LocalDateTime sentAt) {
}
