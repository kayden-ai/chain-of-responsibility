public class CompensationClaimHandler extends FeedbackHandler {

    private static final String[] APPROVAL_KEYWORDS = { "damaged", "broken", "lost", "defective", "never arrived" };

    @Override
    public void handle(Message message) {
        if (message.getType() != MessageType.COMPENSATION_CLAIM) {
            passToNext(message);
            return;
        }

        System.out.println("  [Compensation Claim Handler] Reviewing claim from " + message.getSenderEmail());

        boolean approved = containsKeyword(message.getContent().toLowerCase());
        if (approved) {
            System.out.println("  >> Claim APPROVED. Initiating refund process for " + message.getSenderEmail());
        } else {
            System.out.println("  >> Claim REJECTED. Sending rejection notice to " + message.getSenderEmail());
        }
    }

    private boolean containsKeyword(String content) {
        for (String keyword : APPROVAL_KEYWORDS)
            if (content.contains(keyword)) return true;
        return false;
    }
}
