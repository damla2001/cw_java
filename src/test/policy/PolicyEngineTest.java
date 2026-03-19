package test.policy;

import capability.Capability;
import capability.Read;
import capability.Write;
import logging.AccessLogger;
import model.AccessScope;
import model.Resource;
import model.Role;
import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import policy.AccessDecision;
import policy.PolicyEngine;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PolicyEngineTest {

    private PolicyEngine engine;

    @BeforeEach
    void setUp() {
        engine = new PolicyEngine(new AccessLogger());
    }

    @Test
    void guestCanReadPublicResource() {
        User guest = new User("user1", Role.GUEST);
        Resource lectureMaterial = new Resource("Lecture Material", AccessScope.PUBLIC);

        AccessDecision decision = engine.canRead(new Capability<Read>(guest, lectureMaterial));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void guestCannotReadConfidentialResource() {
        User guest = new User("user1", Role.GUEST);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        AccessDecision decision = engine.canRead(new Capability<Read>(guest, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void studentCannotWriteConfidentialResource() {
        User student = new User("user2", Role.STUDENT);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        AccessDecision decision = engine.canWrite(new Capability<Write>(student, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void adminCanWriteAnyResource() {
        User admin = new User("user3", Role.ADMIN);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        AccessDecision decision = engine.canWrite(new Capability<Write>(admin, examPaper));

        assertEquals(AccessDecision.ALLOW, decision);
    }
    @Test
    void studentCanReadInternalResource() {
        User student = new User("user4", Role.STUDENT);
        Resource coursework = new Resource("Coursework Brief", AccessScope.INTERNAL);

        AccessDecision decision =
                engine.canRead(new Capability<Read>(student, coursework));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void staffCanReadInternalResource() {
        User staff = new User("user5", Role.STAFF);
        Resource coursework = new Resource("Coursework Brief", AccessScope.INTERNAL);

        AccessDecision decision =
                engine.canRead(new Capability<Read>(staff, coursework));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void guestCannotWritePublicResource() {
        User guest = new User("user6", Role.GUEST);
        Resource lectureMaterial = new Resource("Lecture Material", AccessScope.PUBLIC);

        AccessDecision decision =
                engine.canWrite(new Capability<Write>(guest, lectureMaterial));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void staffCannotWriteConfidentialResource() {
        User staff = new User("user7", Role.STAFF);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        AccessDecision decision =
                engine.canWrite(new Capability<Write>(staff, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }
    @Test
    void adminCanReadConfidentialResource() {
        User admin = new User("user8", Role.ADMIN);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        AccessDecision decision =
                engine.canRead(new Capability<Read>(admin, examPaper));

        assertEquals(AccessDecision.ALLOW, decision);
    }
}