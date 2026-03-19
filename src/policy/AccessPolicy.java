package policy;

import capability.Capability;
import capability.Read;
import capability.Write;

public interface AccessPolicy {
    AccessDecision canRead(Capability<Read> capability);
    AccessDecision canWrite(Capability<Write> capability);
}