package edu.university;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class UniversitySystem {
    private final List<UniversityEntity> records = new ArrayList<UniversityEntity>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new UniversitySystem().run();
    }

    private void run() {
        seedSampleRecords();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Select option: ");
            switch (choice) {
                case "1": listRecords(); break;
                case "2": registerRecord(); break;
                case "3": enrollCourse(); break;
                case "4": dropCourse(); break;
                case "5": assessAndApplyGrant(); break;
                case "6": processPayment(); break;
                case "7": viewRecordAndClearance(); break;
                case "8": updateSpecialAttribute(); break;
                case "0": running = false; System.out.println("Shutting down University Enrollment and Billing System..."); break;
                default: System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n=======================================================");
        System.out.println("      UNIVERSITY ENROLLMENT & BILLING SYSTEM");
        System.out.println("=======================================================");
        System.out.println("1. List All Registered Records");
        System.out.println("2. Register New Person");
        System.out.println("3. Enroll Course");
        System.out.println("4. Drop Course");
        System.out.println("5. Assess Tuition / Billing & Apply Grant");
        System.out.println("6. Process Payment");
        System.out.println("7. View Official Record & Check Clearance");
        System.out.println("8. Special Administrative Update");
        System.out.println("0. Exit System");
    }

    private void seedSampleRecords() {
        records.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        records.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        records.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        records.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        records.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));
    }

    private void listRecords() {
        if (records.isEmpty()) { System.out.println("No records are registered."); return; }
        for (int i = 0; i < records.size(); i++) System.out.println(i + ": " + records.get(i).listDescription());
    }

    private void registerRecord() {
        System.out.println("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor)");
        String type = readLine("Select type: ");
        String id = readLine("Enter ID: ");
        String name = readLine("Enter Full Name: ");
        try {
            UniversityEntity entity;
            switch (type) {
                case "1": entity = new RegularUndergrad(id, name, readLine("Enter Degree Program: ")); break;
                case "2": entity = new GraduateStudent(id, name, readLine("Enter Thesis Topic: ")); break;
                case "3": entity = new InternationalExchangeStudent(id, name, readLine("Enter Home University: "), readLine("Enter Visa Status (ACTIVE/EXPIRED): ")); break;
                case "4": entity = new TeachingAssistant(id, name, readLine("Enter Assigned Course to Assist: ")); break;
                case "5": entity = new ExternalAuditor(id, name, readLine("Enter External Organization: ")); break;
                default: System.out.println("[ERROR] Unknown type."); return;
            }
            records.add(entity);
            entity.registerToSystem();
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private void enrollCourse() {
        UniversityEntity entity = selectRecord();
        if (entity == null) return;
        if (!(entity instanceof CourseEnrollee)) { System.out.println("[ERROR] This record cannot enroll in courses."); return; }
        CourseEnrollee enrollee = (CourseEnrollee) entity;
        String code = readLine("Course Code (e.g., IT202): ");
        int units = readInt("Units: ");
        System.out.println(enrollee.enrollCourse(code, units));
    }

    private void dropCourse() {
        UniversityEntity entity = selectRecord();
        if (entity == null) return;
        if (!(entity instanceof CourseEnrollee)) { System.out.println("[ERROR] This record cannot drop courses."); return; }
        System.out.println(((CourseEnrollee) entity).dropCourse(readLine("Course Code to drop: ")));
    }

    private void assessAndApplyGrant() {
        UniversityEntity entity = selectRecord();
        if (entity == null) return;
        if (!(entity instanceof BillingAccount)) { System.out.println("[ERROR] This record has no billing account."); return; }
        BillingAccount account = (BillingAccount) entity;
        System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + account.calculateTuitionOrStipend());
        if (readLine("Apply Grant/Discount? (y/n): ").equalsIgnoreCase("y")) {
            double value = readDouble(account.getGrantPrompt());
            System.out.println(account.applyScholarshipOrGrant(value));
            System.out.println("[ASSESSMENT] Updated Amount: PHP " + account.calculateTuitionOrStipend());
        }
    }

    private void processPayment() {
        UniversityEntity entity = selectRecord();
        if (entity == null) return;
        if (!(entity instanceof BillingAccount)) { System.out.println("[ERROR] This record has no billing account."); return; }
        System.out.println(((BillingAccount) entity).processPayment(readDouble("Enter Payment Amount (PHP): ")));
    }

    private void viewRecordAndClearance() {
        UniversityEntity entity = selectRecord();
        if (entity != null) { entity.issueRecord(); entity.approveClearance(); }
    }

    private void updateSpecialAttribute() {
        UniversityEntity entity = selectRecord();
        if (entity == null) return;
        if (!(entity instanceof AdminUpdatable)) { System.out.println("[ERROR] This record has no special administrative fields."); return; }
        AdminUpdatable target = (AdminUpdatable) entity;
        List<String> actions = target.getAdminActions();
        if (actions.isEmpty()) { System.out.println("[ERROR] This record has no special administrative fields."); return; }
        for (int i = 0; i < actions.size(); i++) System.out.println((i + 1) + ". " + actions.get(i));
        int option = readInt("Select update: ");
        if (option < 1 || option > actions.size()) { System.out.println("[ERROR] Invalid update option."); return; }
        String value = readLine("Enter new value: ");
        try { System.out.println(target.performAdminUpdate(actions.get(option - 1), value)); }
        catch (IllegalArgumentException e) { System.out.println("[ERROR] " + e.getMessage()); }
    }

    private UniversityEntity selectRecord() {
        if (records.isEmpty()) { System.out.println("[ERROR] There are no records to select."); return null; }
        listRecords();
        int index = readInt("Enter Record Index (0 to " + (records.size() - 1) + "): ");
        if (index < 0 || index >= records.size()) { System.out.println("[ERROR] Invalid index."); return null; }
        return records.get(index);
    }

    private String readLine(String prompt) { System.out.print(prompt); return scanner.nextLine().trim(); }

    private int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try { return Integer.parseInt(value); }
            catch (NumberFormatException e) { System.out.println("[ERROR] Enter a whole number."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try { double number = Double.parseDouble(value); if (Double.isFinite(number)) return number; }
            catch (NumberFormatException ignored) { }
            System.out.println("[ERROR] Enter a valid number.");
        }
    }
}
