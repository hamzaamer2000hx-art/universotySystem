package com.digi.studentManagement.service;

import com.digi.studentManagement.entity.ClassSessionEntity;
import com.digi.studentManagement.entity.StudentEntity;
import com.digi.studentManagement.exception.ClassNotFoundException;
import com.digi.studentManagement.exception.DepartmentNotFoundException;
import com.digi.studentManagement.exception.EmailAlreadyInUseException;
import com.digi.studentManagement.exception.StudentNotFoundException;
import com.digi.studentManagement.mapper.StudentMapper;
import com.digi.studentManagement.repository.ClassRepository;
import com.digi.studentManagement.repository.DepartmentRepository;
import com.digi.studentManagement.repository.StudentRepository;
import com.digi.studentManagement.request.StudentRequest;
import com.digi.studentManagement.response.StudentResponse;
import com.digi.studentManagement.utils.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepo;
    private final StudentMapper mapper;
    private final ClassRepository classRepository;
    private final DepartmentRepository departmentRepository;


    /**
     * retrieve a {@link StudentResponse } DTO for a student by thier id
     * @param id the Unique identifier for the student
     * @return a {@link StudentResponse} containing student details
     * throw StudentNotFoundException if the id is not exist in the database
     */
    public StudentResponse getStudentById(final Long id) {
        final var entity = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with id" + id + "not found"));

        return mapper.toResponse(entity);

    }

    /**
     * creates a new  student based on the provided request
     * maps the {@link StudentRequest} to a {@link StudentEntity}.
     * generate a unique email using student first letter of the fist name  + last name with enrollment year
     * validates that the email is not in use
     * fetch and set the Department to the saveStudent to achieve a relation between them
     * save the student Entity to the repository
     *
     * @param request the {@link StudentRequest} containing the student details and department id
     * @return a {@link StudentResponse} DTO representing the created student
     * @throws EmailAlreadyInUseException if the email is already exist
     * @throws DepartmentNotFoundException if the departmentId is not exist
     */
    public StudentResponse saveStudent(final StudentRequest request) {

        final var entity = mapper.toEntity(request);

        String generatedEmail = ValidationUtils.generateEmail(
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEnrollmentYear()
        );
        entity.setEmail(generatedEmail);

        if (studentRepo.existsByEmail(generatedEmail)) {
            throw new EmailAlreadyInUseException("this Email " + generatedEmail + " already in use ");
        }
        final var department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new DepartmentNotFoundException(
                        "Department with ID " + request.getDepartmentId() + " not found"
                ));

        entity.setDepartment(department);

        final var saved = studentRepo.save(entity);

        return mapper.toResponse(saved);
    }

    /**
     * delete a Student by their id
     * @param id the identifier for the student
     * @throws StudentNotFoundException if the student id was not exist
     */
    public void deleteStudentById(Long id) {
        final var entity = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("student with this id " + id + "is not exist"));
        studentRepo.delete(entity);
    }

    /**
     * a List of {@link StudentResponse} retrieve a list of all the students exist in the system
     * @return a list of {@link StudentResponse} containing details of all students
     */
    public List<StudentResponse> getAllStudents() {
        List<StudentEntity> students = studentRepo.findAll();

        return students.stream()
                .map(mapper::toResponse)
                .toList();

    }

    /**
     * update the details of an existing student identified by their id
     * @param id the unique identifier  for the student to be updated
     * @param request the student request containing the updated student details
     * @return the new student that was updated
     */
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        final var entity = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("ID NOT EXIST"));

        mapper.updateEntityFromRequest(request, entity);

        final var updatedStudent = studentRepo.save(entity);

        return mapper.toResponse(updatedStudent);
    }

    /**
     * assign class session by id to student by id to achieve many-to-many relationship
     * @param studentId the student id need to link with class
     * @param classId the id of the classSession to which student should be assigned
     * @throws StudentNotFoundException if no student id found in the system
     * @throws ClassNotFoundException if no class session id found in database
     */
    public void assignClassToStudent(Long studentId, Long classId) {
        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        ClassSessionEntity session = classRepository.findById(classId)
                .orElseThrow(() -> new ClassNotFoundException("ClassSession not found"));

        if (!student.getClassSessions().contains(session)) {
            student.getClassSessions().add(session);
            session.getEnrolledStudents().add(student);

            studentRepo.save(student);
        }
    }
}
