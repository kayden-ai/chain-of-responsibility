public class DevelopmentSuggestionHandler extends FeedbackHandler {

    private static final String[] HIGH_PRIORITY_KEYWORDS = { "crash", "unusable", "urgent", "critical", "broken" };

    @Override
    public void handle(Message message) {
        if (message.getType() != MessageType.DEVELOPMENT_SUGGESTION) {
            passToNext(message);
            return;
        }

        System.out.println("  [Development Suggestion Handler] Logging suggestion from " + message.getSenderEmail());

        String priority = isHighPriority(message.getContent().toLowerCase()) ? "HIGH" : "NORMAL";
        System.out.println("  >> Suggestion logged with " + priority + " priority and added to the product backlog.");
        System.out.println("  >> Confirmation email sent to " + message.getSenderEmail());
    }

    private boolean isHighPriority(String content) {
        for (String keyword : HIGH_PRIORITY_KEYWORDS)
            if (content.contains(keyword)) return true;
        return false;
    }
}
