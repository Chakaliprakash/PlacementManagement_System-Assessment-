package placement;

import placement.model.ApplicationStatus;
import placement.model.Job;
import placement.model.JobApplication;
import placement.model.Student;
import placement.service.PlacementService;
import placement.util.DataLoader;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final PlacementService service = new PlacementService();

    public static void main(String[] args) {
        try {
            DataLoader.loadData(service);
        } catch (IOException e) {
            System.out.println("Could not load initial data: " + e.getMessage());
        }

        int choice;
        do {
            System.out.println("\n========== CAMPUS PLACEMENT SYSTEM ==========");
            System.out.println("1. Register Student");
            System.out.println("2. Admin Menu");
            System.out.println("3. Student Menu");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1 -> registerStudent();
                case 2 -> adminMenu();
                case 3 -> studentMenu();
                case 0 -> System.out.println("Thank you for using Placement System!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void registerStudent() {
        String firstName = readText("Enter First Name: ");
        String lastName = readText("Enter Last Name: ");
        String department = readText("Enter Department: ");

        int[] marks = new int[6];
        System.out.println("Enter marks for 6 semesters (0-100):");
        for (int i = 0; i < marks.length; i++) {
            while (true) {
                System.out.print("Semester " + (i + 1) + ": ");
                int mark = readInt();
                if (mark >= 0 && mark <= 100) {
                    marks[i] = mark;
                    break;
                }
                System.out.println("Marks must be between 0 and 100.");
            }
        }

        Set<String> skills = new HashSet<>();
        System.out.print("Enter skills separated by commas: ");
        for (String skill : sc.nextLine().split(",")) {
            if (!skill.isBlank()) {
                skills.add(skill.trim().toUpperCase(Locale.ROOT));
            }
        }

        int id = service.getNextStudentId();
        service.registerStudent(new Student(id, firstName, lastName, department, marks, skills));
        System.out.println("Your Student ID: " + id);
    }

    private static void adminMenu() {
        int choice;
        do {
            System.out.println("\n============== ADMIN MENU ==============");
            System.out.println("1. View All Students");
            System.out.println("2. Add Job");
            System.out.println("3. View All Jobs");
            System.out.println("4. View All Applications");
            System.out.println("5. Update Application Status");
            System.out.println("6. View Reports");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1 -> viewStudents();
                case 2 -> addJob();
                case 3 -> viewJobs();
                case 4 -> viewApplications(service.getApplications());
                case 5 -> updateApplicationStatus();
                case 6 -> service.showReport();
                case 0 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private static void addJob() {
        String company = readText("Enter Company Name: ");
        String title = readText("Enter Job Title: ");

        System.out.print("Enter Minimum Percentage (0-100): ");
        double percentage = readDouble();
        if (percentage < 0 || percentage > 100) {
            System.out.println("Percentage must be between 0 and 100.");
            return;
        }

        int id = service.getNextJobId();
        service.addJob(new Job(id, company, title, percentage));
    }

    private static void studentMenu() {
        System.out.print("Enter Student ID: ");
        int studentId = readInt();

        Student student = service.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        int choice;
        do {
            System.out.println("\n============== STUDENT MENU ==============");
            System.out.println("1. View My Profile");
            System.out.println("2. View Jobs");
            System.out.println("3. Apply for a Job");
            System.out.println("4. View My Applications");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1 -> student.showProfile();
                case 2 -> viewJobs();
                case 3 -> applyForJob(student);
                case 4 -> viewApplications(service.getApplicationsByStudentId(studentId));
                case 0 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    private static void applyForJob(Student student) {
        if (service.getJobs().isEmpty()) {
            System.out.println("No jobs available.");
            return;
        }

        viewJobs();
        System.out.print("Enter Job ID: ");
        int jobId = readInt();

        Job job = service.getJobById(jobId);
        if (job == null) {
            System.out.println("Job not found!");
            return;
        }

        boolean alreadyApplied = service.getApplicationsByStudentId(student.getId())
                .stream()
                .anyMatch(app -> app.getJobId() == jobId);
        if (alreadyApplied) {
            System.out.println("You have already applied for this job.");
            return;
        }

        double average = student.getAverage();
        System.out.printf("Your Average: %.2f%%%n", average);
        System.out.println("Required Average: " + job.getMinPercentage() + "%");

        if (average < job.getMinPercentage()) {
            System.out.println("Sorry! You are not eligible for this job.");
            return;
        }

        int applicationId = service.getNextApplicationId();
        service.applyJob(new JobApplication(applicationId, student.getId(), jobId, ApplicationStatus.PENDING));
    }

    private static void updateApplicationStatus() {
        if (service.getApplications().isEmpty()) {
            System.out.println("No applications found.");
            return;
        }

        System.out.print("Enter Application ID: ");
        int id = readInt();

        System.out.println("1. SELECTED");
        System.out.println("2. REJECTED");
        System.out.print("Choose Status: ");
        int choice = readInt();

        switch (choice) {
            case 1 -> service.updateStatus(id, ApplicationStatus.SELECTED);
            case 2 -> service.updateStatus(id, ApplicationStatus.REJECTED);
            default -> System.out.println("Invalid status!");
        }
    }

    private static void viewStudents() {
        List<Student> students = service.getStudents();
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student student : students) {
            student.showProfile();
        }
    }

    private static void viewJobs() {
        List<Job> jobs = service.getJobs();
        if (jobs.isEmpty()) {
            System.out.println("No jobs available.");
            return;
        }
        for (Job job : jobs) {
            job.showDetails();
        }
    }

    private static void viewApplications(List<JobApplication> applications) {
        if (applications.isEmpty()) {
            System.out.println("No applications found.");
            return;
        }
        for (JobApplication application : applications) {
            application.showDetails();
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
