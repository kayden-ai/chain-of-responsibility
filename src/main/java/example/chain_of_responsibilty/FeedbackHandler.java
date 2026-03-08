public abstract class FeedbackHandler {
    private FeedbackHandler next;

    public FeedbackHandler setNext(FeedbackHandler next) {
        this.next = next;
        return next;
    }

    public void handle(Message message) {
        if (next != null) next.handle(message);
        else System.out.println("  No handler found for message type: " + message.getType());
    }

    protected void passToNext(Message message) {
        if (next != null) next.handle(message);
    }
}
