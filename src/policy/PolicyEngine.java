package policy;

import capability.Capability;
import capability.Read;
import capability.Write;
import logging.AccessLogger;
import logging.LogEntry;
import model.AccessScope;
import model.Resource;
import model.Role;
import model.User;

public class PolicyEngine implements AccessPolicy {

    private final AccessLogger logger;

    public PolicyEngine(AccessLogger logger) {
        this.logger = logger;
    }

    @Override
    public AccessDecision canRead(Capability<Read> capability) {
        User user = capability.getUser();
        Resource resource = capability.getResource();

        Role role = user.getRole();
        AccessScope scope = resource.getScope();

        AccessDecision decision;

        switch (role) {
            case ADMIN:
                decision = AccessDecision.ALLOW;
                break;

            case STAFF:
                decision = AccessDecision.ALLOW;
                break;

            case STUDENT:
                if (scope == AccessScope.PUBLIC || scope == AccessScope.INTERNAL) {
                    decision = AccessDecision.ALLOW;
                } else {
                    decision = AccessDecision.REFUSE;
                }
                break;

            case GUEST:
                if (scope == AccessScope.PUBLIC) {
                    decision = AccessDecision.ALLOW;
                } else {
                    decision = AccessDecision.REFUSE;
                }
                break;

            default:
                decision = AccessDecision.REFUSE;
        }

        logger.log(new LogEntry(
                user.getId(),
                user.getRole().name(),
                resource.getName(),
                "READ",
                decision.name()
        ));

        return decision;
    }

    @Override
    public AccessDecision canWrite(Capability<Write> capability) {
        User user = capability.getUser();
        Resource resource = capability.getResource();

        Role role = user.getRole();
        AccessScope scope = resource.getScope();

        AccessDecision decision;

        switch (role) {
            case ADMIN:
                decision = AccessDecision.ALLOW;
                break;

            case STAFF:
                if (scope == AccessScope.INTERNAL) {
                    decision = AccessDecision.ALLOW;
                } else {
                    decision = AccessDecision.REFUSE;
                }
                break;

            case STUDENT:
            case GUEST:
            default:
                decision = AccessDecision.REFUSE;
        }

        logger.log(new LogEntry(
                user.getId(),
                user.getRole().name(),
                resource.getName(),
                "WRITE",
                decision.name()
        ));

        return decision;
    }
}