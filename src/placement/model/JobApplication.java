package placement.model;

public class JobApplication {
    private final int id;
    private final int studentId;
    private final int jobId;
    private ApplicationStatus status;

    public JobApplication(int id, int studentId, int jobId, ApplicationStatus status) {
        this.id = id;
        this.studentId = studentId;
        this.jobId = jobId;
        this.status = status;
    }

    public void updateStatus(ApplicationStatus status) {
        this.status = status;
        System.out.println("Application status updated successfully!");
    }

    public void showDetails() {
        System.out.println("\n======= JOB APPLICATION DETAILS =======");
        System.out.println("Application ID : " + id);
        System.out.println("Student ID     : " + studentId);
        System.out.println("Job ID         : " + jobId);
        System.out.println("Status         : " + status);
        System.out.println("=======================================");
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getJobId() {
        return jobId;
    }

    public ApplicationStatus getStatus() {
        return status;
    }
}
