public class GeneralFeedbackHandler extends FeedbackHandler {

    @Override
    public void handle(Message message) {
        if (message.getType() != MessageType.GENERAL_FEEDBACK) {
            passToNext(message);
            return;
        }

        System.out.println("  [General Feedback Handler] Analyzing feedback from " + message.getSenderEmail());

        String sentiment = analyzeSentiment(message.getContent().toLowerCase());
        System.out.println("  >> Sentiment detected: " + sentiment);
        System.out.println("  >> Thank-you response sent to " + message.getSenderEmail());
    }

    private String analyzeSentiment(String content) {
        int positive = countMatches(content, new String[]{ "great", "love", "excellent", "amazing", "good", "happy" });
        int negative = countMatches(content, new String[]{ "bad", "terrible", "awful", "hate", "poor", "disappointed" });
        if (positive > negative) return "POSITIVE";
        if (negative > positive) return "NEGATIVE";
        return "NEUTRAL";
    }

    private int countMatches(String content, String[] keywords) {
        int count = 0;
        for (String keyword : keywords)
            if (content.contains(keyword)) count++;
        return count;
    }
}
