package com.ashish.Email_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
    @Query("SELECT e.firstName FROM Estudiante e WHERE e.email = :email")
    String findFirstNameByEmail(String email);

    @Query("SELECT id_estudiante FROM estudiante WHERE id_estudiante = ?1")
    Integer getStudentId(Integer constantValue);

    @Query("SELECT COUNT(*) FROM estudiante")
    Integer countStudentRecords();

    @Query("SELECT SUM(promedio) FROM estudiante")
    BigDecimal sumPromedio();

    @Query("SELECT e.promedio FROM Estudiante e")
    List<BigDecimal> findAllGpa();

    @Query("SELECT nombre1, apellido1 FROM estudiante WHERE promedio > 4.0")
    List<StudentDTO> getHighAchievingStudents();

    @Query("SELECT MIN(promedio) FROM estudiante")
    Double findMinGpa();

    @Query("SELECT AVG(promedio) FROM estudiante")
    Double findAvgGpa();

    @Query("SELECT MAX(promedio) FROM estudiante")
    Double findMaxGpa();

    @Query(value = "SELECT COUNT(*) FROM information_schema.tables WHERE table_name = 'estudiante'", nativeQuery = true)
    boolean exists();
}

class EstudianteRepositoryImpl {
    private final EstudianteRepository estudianteRepository;

    public EstudianteRepositoryImpl(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public String getStudentFirstName(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        String firstName = estudianteRepository.findFirstNameByEmail(email);
        if (firstName == null) {
            throw new NoSuchElementException("No student found with email: " + email);
        }
        return firstName;
    }

    public Integer getStudentId(Integer constantValue) {
        if (constantValue == null) {
            throw new IllegalArgumentException("Invalid student ID");
        }
        Integer studentId = estudianteRepository.getStudentId(constantValue);
        if (studentId == null) {
            throw new NoSuchElementException("No student found with ID " + constantValue);
        }
        return studentId;
    }

    public Integer countStudentRecords() {
        Integer studentCount = estudianteRepository.countStudentRecords();
        if (studentCount == null) {
            throw new RuntimeException("The estudiante table does not exist or is empty.");
        }
        return studentCount;
    }

    public String calculateStudentPerformance() {
        BigDecimal total = estudianteRepository.sumPromedio();
        if (total == null) {
            return "No students found";
        }
        if (total.compareTo(new BigDecimal(100)) > 0) {
            return "Total: " + total + ", Performance: ok";
        } else if (total.compareTo(new BigDecimal(50)) > 0) {
            return "Total: " + total + ", Performance: kind";
        } else {
            return "Total: " + total + ", Performance: yes";
        }
    }

    public List<StudentDTO> getHighAchievingStudents() {
        List<StudentDTO> students = estudianteRepository.getHighAchievingStudents();
        if (students.isEmpty()) {
            throw new NoSuchElementException("No high-achieving students found.");
        }
        return students;
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}