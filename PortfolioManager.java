package projetojava;

import java.util.*;

public class PortfolioManager {

    private List<Project> projects;

    public PortfolioManager() {
        projects = Storage.load();
    }

    public void addProject(Project p) {
        projects.add(p);
        Storage.save(projects);
    }

    public List<Project> getProjects() {
        return projects;
    }

    public Project findById(int id) {
        for (Project p : projects) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public boolean removeProject(int id) {
        Project p = findById(id);
        if (p != null) {
            projects.remove(p);
            Storage.save(projects);
            return true;
        }
        return false;
    }

    public void editProject(int id, String title, String desc, String cat) {
        Project p = findById(id);
        if (p != null) {
            p.setTitle(title);
            p.setDescription(desc);
            p.setCategory(cat);
            Storage.save(projects);
        }
    }

    public List<Project> searchByCategory(String category) {
        List<Project> result = new ArrayList<>();
        for (Project p : projects) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }
}
