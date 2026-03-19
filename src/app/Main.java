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
        User staff = new User("user4", Role.STAFF);

        Resource lectureMaterial = new Resource("Lecture Material", AccessScope.PUBLIC);
        Resource courseworkBrief = new Resource("Coursework Brief", AccessScope.INTERNAL);
        Resource examPaper = new Resource("Exam Paper", AccessScope.CONFIDENTIAL);

        System.out.println("\nUSERS:");
        System.out.println("Guest, Student, Admin, Staff");

        System.out.println("\nCONCURRENT DEMO with DIFFERENT RESOURCES:");

        Thread t1 = new Thread(() -> {
            System.out.println("[THREAD] Guest reads Lecture Material: " +
                    engine.canRead(new Capability<Read>(guest, lectureMaterial)));
        });

        Thread t2 = new Thread(() -> {
            System.out.println("[THREAD] Student reads Coursework Brief: " +
                    engine.canRead(new Capability<Read>(student, courseworkBrief)));
        });

        Thread t3 = new Thread(() -> {
            System.out.println("[THREAD] Admin writes Exam Paper: " +
                    engine.canWrite(new Capability<Write>(admin, examPaper)));
        });

        Thread t4 = new Thread(() -> {
            System.out.println("[THREAD] Staff writes Coursework Brief: " +
                    engine.canWrite(new Capability<Write>(staff, courseworkBrief)));
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nCONCURRENT DEMO - SAME RESOURCE:");

        Thread t5 = new Thread(() -> {
            System.out.println("[THREAD] Guest reads Exam Paper: " +
                    engine.canRead(new Capability<Read>(guest, examPaper)));
        });

        Thread t6 = new Thread(() -> {
            System.out.println("[THREAD] Student reads Exam Paper: " +
                    engine.canRead(new Capability<Read>(student, examPaper)));
        });

        Thread t7 = new Thread(() -> {
            System.out.println("[THREAD] Admin reads Exam Paper: " +
                    engine.canRead(new Capability<Read>(admin, examPaper)));
        });

        t5.start();
        t6.start();
        t7.start();

        try {
            t5.join();
            t6.join();
            t7.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nLOG COUNT:");
        System.out.println("Total log entries recorded: " + logger.getLogs().size());
    }
}
