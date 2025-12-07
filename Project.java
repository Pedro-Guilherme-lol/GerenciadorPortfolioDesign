package projetojava;

public class Project {
    private static int NEXT_ID = 1;

    private int id;
    private String title;
    private String description;
    private String category;

    public Project(String title, String description, String category) {
        this.id = NEXT_ID++;
        this.title = title;
        this.description = description;
        this.category = category;
    }

    public Project(int id, String title, String description, String category) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        if (id >= NEXT_ID) NEXT_ID = id + 1;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(String category) { this.category = category; }

    public String toJson() {
        return String.format(
            "{ \"id\": %d, \"title\": \"%s\", \"description\": \"%s\", \"category\": \"%s\" }",
            id, title, description, category
        );
    }

    @Override
    public String toString() {
        return id + " - " + title + " (" + category + ")";
    }
}
