package creational.contextual;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class UsageExampleContextualFactory {
    private static final Logger LOG = Logger.getLogger(UsageExampleContextualFactory.class.getName());

    public static void main(String[] args) {
        ContextualFactory factory = new ContextualFactory();

        factory.register("email", ctx -> "email".equals(ctx.getString("channel")), ctx -> {
            if ("transient".equals(ctx.getString("mode"))) {
                throw new TransientCreationException("Simulated transient SMTP failure");
            }
            return new EmailSender("noreply@example.org");
        });

        Map<String,Object> attrs = new HashMap<>();
        attrs.put("channel", "email");
        attrs.put("mode", "transient");
        Context ctx = new Context(attrs);

        factory.createWithImmediateRetry(ctx, 3)
               .ifPresentOrElse(Product::execute, () -> LOG.severe("Creation failed after retries"));
    }
}
