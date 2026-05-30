package com.aiadaptive.services;

import com.aiadaptive.domain.Student;
import com.aiadaptive.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class responsible for managing student accounts
     * in the AI Adaptive Learning System.
     *
     * @author Rodrigue Ndzana
     * @version 1.0
     * @since 1.0
     */
@Service
    public class StudentService {

    private final StudentRepository repo;

    /**
     * Constructs a new {@code StudentService} with the given student repository.
             *
             * @param repo the repository used for student persistence operations
             */
    public StudentService(StudentRepository repo) {
                this.repo = repo;
    }

    /**
     * Creates and persists a new student profile.
         *
         * <p>Validates that the student's name is not {@code null} or empty before persisting.</p>
         *
         * @param student the {@link Student} object to be created; must not be {@code null}
     * @return the saved {@link Student} object
         * @throws IllegalArgumentException if the student's name is null or empty
         */
    public Student createStudent(Student student) {
                if (student.getName() == null || student.getName().isBlank()) {
                                throw new IllegalArgumentException(
                                                        "Student name must not be null or empty. Provided value: '"
                                                        + student.getName() + "'");
                }
                return repo.save(student);
    }

    /**
     * Retrieves all registered students from the repository.
             *
             * @return a {@link List} of all {@link Student} objects;
             *         returns an empty list if no students are registered
             */
    public List<Student> getAllStudents() {
                return repo.findAll();
    }

    /**
     * Retrieves a student by their unique identifier.
             *
             * @param id the unique identifier of the student to retrieve
             * @return the {@link Student} with the given {@code id}
             * @throws IllegalArgumentException if no student with the given {@code id} is found
             */
    public Student getStudentById(String id) {
                return repo.findById(id)
                                    .orElseThrow(() -> new IllegalArgumentException(
                                                                "No student found with id: '" + id + "'. "
                                                                + "Please verify the student ID and try again."));
    }
    }
