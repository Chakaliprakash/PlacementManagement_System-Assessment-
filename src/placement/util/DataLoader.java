package placement.util;

import placement.model.Job;
import placement.model.Student;
import placement.service.PlacementService;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class DataLoader {

    public static void loadData(PlacementService service) throws IOException {
        Path path = Path.of("DataLoader.txt");
        if (!Files.exists(path)) {
            throw new IOException("DataLoader.txt not found!");
        }

        String section = "";
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.equals("50 DUMMY STUDENTS")) {
                    section = "STUDENTS";
                    continue;
                }
                if (line.equals("50 DUMMY JOBS")) {
                    section = "JOBS";
                    continue;
                }
                if (line.equals("SAMPLE TEST SCENARIOS")) {
                    break;
                }
                if (line.isEmpty() || line.startsWith("-") || !line.contains("|")) {
                    continue;
                }

                String[] data = line.split("\\|");
                for (int i = 0; i < data.length; i++) {
                    data[i] = data[i].trim();
                }

                if (section.equals("STUDENTS") && data.length == 6) {
                    int[] marks = parseMarks(data[4]);
                    Set<String> skills = parseSkills(data[5]);
                    Student student = new Student(service.getNextStudentId(), data[1], data[2], data[3], marks, skills);
                    service.registerStudent(student, false);
                } else if (section.equals("JOBS") && data.length == 4) {
                    double minPct = Double.parseDouble(data[3].replace("%", "").trim());
                    Job job = new Job(service.getNextJobId(), data[1], data[2], minPct);
                    service.addJob(job, false);
                }
            }
        }

        System.out.println("\nSample data loaded successfully!");
        System.out.println("Students Loaded: " + service.getStudents().size());
        System.out.println("Jobs Loaded    : " + service.getJobs().size());
    }

    private static int[] parseMarks(String rawMarks) {
        String[] values = rawMarks.split(",");
        int[] marks = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            marks[i] = Integer.parseInt(values[i].trim());
        }
        return marks;
    }

    private static Set<String> parseSkills(String rawSkills) {
        Set<String> skills = new HashSet<>();
        for (String skill : rawSkills.split(",")) {
            if (!skill.isBlank()) {
                skills.add(skill.trim().toUpperCase(Locale.ROOT));
            }
        }
        return skills;
    }
}
