package creational.prototype;

import java.util.logging.Logger;

public class UsageExamplePrototypePool {
    private static final Logger LOG = Logger.getLogger(UsageExamplePrototypePool.class.getName());

    public static void main(String[] args) {
        Report template = new Report("sales-q3");
        PrototypePool<Report> pool = new PrototypePool<>(3, template, true);

        Report r = pool.borrow();
        if (r == null) { LOG.severe("No report available and creation not allowed"); return; }
        try {
            r.buildFor("bob@example.com");
            System.out.println("Payload: " + r.payload());
        } finally {
            pool.release(r);
        }
        System.out.println("Pool available: " + pool.available());
    }
}
