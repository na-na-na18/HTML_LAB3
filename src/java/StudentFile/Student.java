package StudentFile;

public class Student {

    private String name;
    private String course;
    private String yearLevel;

    public Student(String name, String course, String yearLevel) {
        this.name = name;
        this.course = course;
        this.yearLevel = yearLevel;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getYearLevel() {
        return yearLevel;
    }

    public String toFileFormat() {
        return "Name: " + name
                + " | Course: " + course
                + " | Year Level: " + yearLevel;
    }
}

