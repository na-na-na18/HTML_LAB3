package StudentFile;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentFileHandler {

    private static final String FILE_NAME = "students.txt";

    public void saveStudent(Student student) throws IOException {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(FILE_NAME, true))) {

            writer.println(student.toFileFormat());
        }
    }
}

