package placement.util;

import placement.model.JobApplication;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManagerApplicationOpe {
    private static final String DIRECTORY = "placement_data/";
    private final FileManager manager = new FileManager();

    public void saveApplications(List<JobApplication> applications) {
        List<String> records = new ArrayList<>();
        for (JobApplication application : applications) {
            records.add(application.toString());
        }
        manager.saveData(records, "applications.txt");
    }

    public List<String> loadApplications() {
        return manager.loadData("applications.txt");
    }

    public void saveReport(String report) {
        new File(DIRECTORY).mkdirs();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DIRECTORY + "placement_report.txt"))) {
            writer.write(report);
            System.out.println("Report saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
        }
    }
}
