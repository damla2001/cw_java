package logging;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AccessLogger {
    private final List<LogEntry> logs = Collections.synchronizedList(new ArrayList<>());

    public void log(LogEntry entry) {
        logs.add(entry);
        System.out.println(entry);
    }

    public List<LogEntry> getLogs() {
        return Collections.unmodifiableList(logs);
    }
}
