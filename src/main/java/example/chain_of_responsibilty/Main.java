public class Main {

    public static void main(String[] args) {
        FeedbackHandler compensationHandler  = new CompensationClaimHandler();
        FeedbackHandler contactHandler       = new ContactRequestHandler();
        FeedbackHandler suggestionHandler    = new DevelopmentSuggestionHandler();
        FeedbackHandler generalHandler       = new GeneralFeedbackHandler();

        compensationHandler
            .setNext(contactHandler)
            .setNext(suggestionHandler)
            .setNext(generalHandler);

        Message[] messages = {
            new Message(MessageType.COMPENSATION_CLAIM,     "My package never arrived and I want a refund.",         "alice@example.com"),
            new Message(MessageType.COMPENSATION_CLAIM,     "I am not satisfied and want compensation.",             "bob@example.com"),
            new Message(MessageType.CONTACT_REQUEST,        "I have a question about my invoice from last month.",   "carol@example.com"),
            new Message(MessageType.CONTACT_REQUEST,        "I need help tracking my shipment.",                     "dave@example.com"),
            new Message(MessageType.DEVELOPMENT_SUGGESTION, "It would be great to have a dark mode in the app.",     "eve@example.com"),
            new Message(MessageType.DEVELOPMENT_SUGGESTION, "The app keeps crashing on the checkout page, urgent!",  "frank@example.com"),
            new Message(MessageType.GENERAL_FEEDBACK,       "I love the new design, it looks amazing!",             "grace@example.com"),
            new Message(MessageType.GENERAL_FEEDBACK,       "The last update was terrible, very disappointed.",      "henry@example.com"),
        };

        System.out.println("=".repeat(65));
        System.out.println("         Customer Feedback Handler — Chain of Responsibility");
        System.out.println("=".repeat(65));

        for (Message message : messages) {
            System.out.println("\nIncoming: " + message);
            compensationHandler.handle(message);
            System.out.println("-".repeat(65));
        }
    }
}
