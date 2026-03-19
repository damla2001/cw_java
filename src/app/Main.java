package app;

import capability.Capability;
import capability.Read;
import capability.Write;
import logging.AccessLogger;
import model.AccessScope;
import model.Resource;
import model.Role;
import model.User;
import policy.PolicyEngine;

public class Main {

    public static void main(String[] args) {
        AccessLogger logger = new AccessLogger();
        PolicyEngine engine = new PolicyEngine(logger);

        User guest = new User("user1", Role.GUEST);
        User student = new User("user2", Role.STUDENT);
        User admin = new User("user3", Role.ADMIN);

        Resource lectureMaterial = new Resource("Lecture Material", AccessScope.PUBLIC);
        Resource courseworkBrief = new Resource("Coursework Brief", AccessScope.INTERNAL);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        System.out.println("\n ACCESS DEMO :");

        System.out.println("Guest reads Lecture Material: " +
                engine.canRead(new Capability<Read>(guest, lectureMaterial)));

        System.out.println("Guest reads Exam Paper: " +
                engine.canRead(new Capability<Read>(guest, examPaper)));

        System.out.println("Student reads Coursework Brief: " +
                engine.canRead(new Capability<Read>(student, courseworkBrief)));

        System.out.println("Student writes Exam Paper: " +
                engine.canWrite(new Capability<Write>(student, examPaper)));

        System.out.println("Admin writes Exam Paper: " +
                engine.canWrite(new Capability<Write>(admin, examPaper)));

        System.out.println("\nLOG COUNT:");
        System.out.println("Total log entries: " + logger.getLogs().size());
    }
}