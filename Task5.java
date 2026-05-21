import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Task5 {

    private static final Logger logger =
            LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {

        try {

            // FIX: Validation failure should use IllegalArgumentException
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            // FIX: Added null-safe empty check
            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {

            // FIX: Expected validation failures should be logged cleanly
            logger.warn("Validation failed: {}", e.getMessage());

            // FIX: Never return null to avoid NullPointerException
            return ValidationResult.invalid(e.getMessage());

        } catch (Exception e) {

            // FIX: Unexpected exceptions should include stack trace
            logger.error("Unexpected error during validation", e);

            return ValidationResult.invalid("Unexpected validation error");
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Added null check before calling isValid()
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // FIX: Exception should never be silently swallowed
                logger.error("Failed to process document in batch", e);
            }
        }
    }
}
