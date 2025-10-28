package com.digi.studentManagement.utils;

import com.digi.studentManagement.entity.ClassSessionEntity;
import com.digi.studentManagement.entity.StudentEntity;
import com.digi.studentManagement.exception.ReportWriteException;

import java.io.FileWriter;
import java.io.IOException;

public class FileUtils {

    /**
     * Writes a detailed report of a given student to a specified file path.
     * <p>
     * The report includes student information such as ID, name, email, phone number,
     * enrollment year, department, and all enrolled classes.
     * </p>
     *
     * @param student  the {@link Student} whose report should be written
     * @param filePath the destination file path where the report will be saved
     * @throws ReportWriteException if an {@link IOException} occurs while writing to the file
     */
    public static void writeStudentReport(StudentEntity student, String filePath) throws ReportWriteException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("Student Report\n");
            writer.write("ID: " + student.getId() + "\n");
            writer.write("Name: " + student.getFirstName() + "\n");
            writer.write("Email: " + student.getEmail() + "\n");
            writer.write("Phone: " + student.getPhoneNumber() + "\n");
            writer.write("Enrollment Year: " + student.getEnrollmentYear() + "\n");
            writer.write("Department: " + student.getDepartment().getName() + "\n");
            writer.write("Enrolled Classes:\n");
            for (ClassSessionEntity cs : student.getClassSessions()) {
                writer.write("  - " + cs.getCourses().getFirst().getTitle() + " (" + cs.getCourses().getClass() + ")\n");
            }
        } catch (IOException e) {
            throw new ReportWriteException("Error writing student report to " + filePath);
        }
    }
}
