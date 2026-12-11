package placement.util;

import placement.model.Job;
import placement.model.Student;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String DIRECTORY = "placement_data/";

    public void saveData(List<String> data, String fileName) {
        new File(DIRECTORY).mkdirs();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DIRECTORY + fileName))) {
            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Successfully saved " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public List<String> loadData(String fileName) {
        List<String> data = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(DIRECTORY + fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                data.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
        return data;
    }

    public void saveStudents(List<Student> students) {
        List<String> records = new ArrayList<>();
        for (Student student : students) {
            records.add(student.toString());
        }
        saveData(records, "students.txt");
    }

    public List<String> loadStudents() {
        return loadData("students.txt");
    }

    public void saveJobs(List<Job> jobs) {
        List<String> records = new ArrayList<>();
        for (Job job : jobs) {
            records.add(job.toString());
        }
        saveData(records, "jobs.txt");
    }

    public List<String> loadJobs() {
        return loadData("jobs.txt");
    }
}
