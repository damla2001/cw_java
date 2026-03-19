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
    private AccessLogger logger;

    private User guest;
    private User student;
    private User admin;
    private User staff;

    private Resource lectureMaterial;
    private Resource courseworkBrief;
    private Resource examPaper;

    @BeforeEach
    void setUp() {
        logger = new AccessLogger();
        engine = new PolicyEngine(logger);

        guest = new User("user1", Role.GUEST);
        student = new User("user2", Role.STUDENT);
        admin = new User("user3", Role.ADMIN);
        staff = new User("user4", Role.STAFF);

        lectureMaterial = new Resource("Lecture Material", AccessScope.PUBLIC);
        courseworkBrief = new Resource("Coursework Brief", AccessScope.INTERNAL);
        examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);
    }

    @Test
    void guestCanReadPublicResource() {
        AccessDecision decision =
                engine.canRead(new Capability<Read>(guest, lectureMaterial));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void guestCannotReadConfidentialResource() {
        AccessDecision decision =
                engine.canRead(new Capability<Read>(guest, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void studentCanReadInternalResource() {
        AccessDecision decision =
                engine.canRead(new Capability<Read>(student, courseworkBrief));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void studentCannotReadConfidentialResource() {
        AccessDecision decision =
                engine.canRead(new Capability<Read>(student, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void adminCanReadConfidentialResource() {
        AccessDecision decision =
                engine.canRead(new Capability<Read>(admin, examPaper));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void guestCannotWritePublicResource() {
        AccessDecision decision =
                engine.canWrite(new Capability<Write>(guest, lectureMaterial));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void studentCannotWriteConfidentialResource() {
        AccessDecision decision =
                engine.canWrite(new Capability<Write>(student, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void staffCanWriteInternalResource() {
        AccessDecision decision =
                engine.canWrite(new Capability<Write>(staff, courseworkBrief));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void staffCannotWriteConfidentialResource() {
        AccessDecision decision =
                engine.canWrite(new Capability<Write>(staff, examPaper));

        assertEquals(AccessDecision.REFUSE, decision);
    }

    @Test
    void adminCanWriteConfidentialResource() {
        AccessDecision decision =
                engine.canWrite(new Capability<Write>(admin, examPaper));

        assertEquals(AccessDecision.ALLOW, decision);
    }

    @Test
    void sameResourceProducesDifferentResults() {
        AccessDecision guestDecision =
                engine.canRead(new Capability<Read>(guest, examPaper));
        AccessDecision studentDecision =
                engine.canRead(new Capability<Read>(student, examPaper));
        AccessDecision adminDecision =
                engine.canRead(new Capability<Read>(admin, examPaper));

        assertEquals(AccessDecision.REFUSE, guestDecision);
        assertEquals(AccessDecision.REFUSE, studentDecision);
        assertEquals(AccessDecision.ALLOW, adminDecision);
    }

    @Test
    void accessAttemptIsLogged() {
        engine.canRead(new Capability<Read>(guest, lectureMaterial));

        assertEquals(1, logger.getLogs().size());
        assertEquals("READ", logger.getLogs().get(0).getAction());
        assertEquals("ALLOW", logger.getLogs().get(0).getDecision());
    }
}









