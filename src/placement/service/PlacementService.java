package placement.service;

import placement.model.Admin;
import placement.model.ApplicationStatus;
import placement.model.Job;
import placement.model.JobApplication;
import placement.model.Student;

import java.util.ArrayList;
import java.util.List;

public class PlacementService {
    private final List<Student> students = new ArrayList<>();
    private final List<Admin> admins = new ArrayList<>();
    private final List<Job> jobs = new ArrayList<>();
    private final List<JobApplication> applications = new ArrayList<>();

    public void registerStudent(Student student) {
        registerStudent(student, true);
    }

    public void registerStudent(Student student, boolean showMessage) {
        students.add(student);
        if (showMessage) {
            System.out.println("Student Registered Successfully");
        }
    }

    public void registerAdmin(Admin admin) {
        admins.add(admin);
        System.out.println("Admin Registered Successfully");
    }

    public void addJob(Job job) {
        addJob(job, true);
    }

    public void addJob(Job job, boolean showMessage) {
        jobs.add(job);
        if (showMessage) {
            System.out.println("Job Registered Successfully");
        }
    }

    public void applyJob(JobApplication application) {
        boolean studentExists = getStudentById(application.getStudentId()) != null;
        boolean jobExists = getJobById(application.getJobId()) != null;

        if (!studentExists || !jobExists) {
            System.out.println("Invalid student or job ID!");
            return;
        }
        applications.add(application);
        System.out.println("Job Application Submitted Successfully");
    }

    public void updateStatus(int applicationId, ApplicationStatus status) {
        for (JobApplication application : applications) {
            if (application.getId() == applicationId) {
                application.updateStatus(status);
                return;
            }
        }
        System.out.println("Job Application Not Found");
    }

    public void showReport() {
        System.out.println("\n========== PLACEMENT REPORT ==========");
        System.out.println("Total Students     : " + students.size());
        System.out.println("Total Admins       : " + admins.size());
        System.out.println("Total Jobs         : " + jobs.size());
        System.out.println("Total Applications : " + applications.size());
        System.out.println("\n------- APPLICATION DETAILS -------");

        if (applications.isEmpty()) {
            System.out.println("No applications yet.");
        } else {
            for (JobApplication application : applications) {
                application.showDetails();
            }
        }
        System.out.println("======================================");
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Job> getJobs() {
        return jobs;
    }

    public List<JobApplication> getApplications() {
        return applications;
    }

    public Student getStudentById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }

    public Job getJobById(int id) {
        return jobs.stream().filter(j -> j.getId() == id).findFirst().orElse(null);
    }

    public List<JobApplication> getApplicationsByStudentId(int studentId) {
        return applications.stream().filter(a -> a.getStudentId() == studentId).toList();
    }

    public int getNextStudentId() {
        return students.stream().mapToInt(Student::getId).max().orElse(0) + 1;
    }

    public int getNextJobId() {
        return jobs.stream().mapToInt(Job::getId).max().orElse(0) + 1;
    }

    public int getNextApplicationId() {
        return applications.stream().mapToInt(JobApplication::getId).max().orElse(0) + 1;
    }
}
