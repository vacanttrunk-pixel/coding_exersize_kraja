package creational.prototype;

import java.util.UUID;

public class Report implements Prototype<Report> {
    private final String templateId;
    private String correlationId;
    private transient String builtPayload;

    public Report(String templateId) {
        this.templateId = templateId;
        this.correlationId = UUID.randomUUID().toString();
    }

    public void buildFor(String user) {
        this.builtPayload = "REPORT{" + templateId + "} for " + user + " id=" + correlationId;
    }
    public String payload() { return builtPayload; }

    @Override public Report copy() { return new Report(this.templateId); }

    @Override public void reset() {
        this.builtPayload = null;
        this.correlationId = UUID.randomUUID().toString();
    }
}
