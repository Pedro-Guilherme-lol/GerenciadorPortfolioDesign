package projetojava;

import java.io.*;
import java.util.*;

public class Storage {

    private static final String FILE = "portfolio.json";

    public static List<Project> load() {
        List<Project> projects = new ArrayList<>();

        File file = new File(FILE);
        if (!file.exists()) return projects;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("{")) {
                    line = line.replace("{", "")
                               .replace("}", "")
                               .replace("\"", "");

                    String[] parts = line.split(",");

                    int id = Integer.parseInt(parts[0].split(":")[1].trim());
                    String title = parts[1].split(":")[1].trim();
                    String desc = parts[2].split(":")[1].trim();
                    String cat = parts[3].split(":")[1].trim();

                    projects.add(new Project(id, title, desc, cat));
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar arquivo.");
        }

        return projects;
    }

    public static void save(List<Project> projects) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE))) {
            writer.println("[");
            for (int i = 0; i < projects.size(); i++) {
                writer.print("  " + projects.get(i).toJson());
                if (i < projects.size() - 1) writer.println(",");
            }
            writer.println("\n]");
        } catch (Exception e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }
}
