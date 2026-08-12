package knowmaj;

public class Majors {
    private int id;
    private String name;
    private String imagePath;
    private String faculty;

    public Majors(int id, String name, String imagePath, String faculty) {
        this.id = id;
        this.name = name;
        this.imagePath = imagePath;
        this.faculty = faculty;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getFaculty() {
        return faculty;
    }
}
