public class ContactRequestHandler extends FeedbackHandler {

    @Override
    public void handle(Message message) {
        if (message.getType() != MessageType.CONTACT_REQUEST) {
            passToNext(message);
            return;
        }

        System.out.println("  [Contact Request Handler] Processing request from " + message.getSenderEmail());

        String department = resolveDepartment(message.getContent().toLowerCase());
        System.out.println("  >> Forwarded to the " + department + " department. Response expected within 24 hours.");
    }

    private String resolveDepartment(String content) {
        if (content.contains("bill") || content.contains("invoice") || content.contains("payment")) return "Billing";
        if (content.contains("ship") || content.contains("deliver") || content.contains("track"))  return "Logistics";
        if (content.contains("tech") || content.contains("bug") || content.contains("error"))      return "Technical Support";
        return "Customer Service";
    }
}
