package creational.contextual;

import java.util.Map;
import java.util.Objects;

public final class Context {
    private final Map<String, Object> attrs;
    public Context(Map<String, Object> attrs) {
         this.attrs = Objects.requireNonNull(attrs, "attrs"); 
    }
    public Object get(String key) { 
        return attrs.get(key); 
    }
    public String getString(String key) { 
        Object v = attrs.get(key); return v == null ? null : v.toString(); 
    }
}
