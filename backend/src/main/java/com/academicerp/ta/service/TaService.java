package com.academicerp.ta.service;

import com.academicerp.ta.dto.AssignTaRequest;
import com.academicerp.ta.dto.CourseDto;
import com.academicerp.ta.dto.StudentDto;
import com.academicerp.ta.dto.TaDto;
import com.academicerp.ta.entity.Course;
import com.academicerp.ta.entity.CourseTa;
import com.academicerp.ta.entity.Employee;
import com.academicerp.ta.entity.Student;
import com.academicerp.ta.exception.ApiException;
import com.academicerp.ta.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaService {

    /** A student may be TA for at most this many courses. */
    public static final int MAX_COURSES_PER_TA = 2;

    private final EmployeeRepository employeeRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final FacultyCourseRepository facultyCourseRepository;
    private final StudentCourseRepository studentCourseRepository;
    private final CourseTaRepository courseTaRepository;

    // Constructor injection: Spring passes in the repositories automatically
    public TaService(EmployeeRepository employeeRepository,
                     StudentRepository studentRepository,
                     CourseRepository courseRepository,
                     FacultyCourseRepository facultyCourseRepository,
                     StudentCourseRepository studentCourseRepository,
                     CourseTaRepository courseTaRepository) {
        this.employeeRepository = employeeRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.facultyCourseRepository = facultyCourseRepository;
        this.studentCourseRepository = studentCourseRepository;
        this.courseTaRepository = courseTaRepository;
    }

    // ---------- Faculty (Normal User) ----------

    /** The courses for the dropdown: only the ones this faculty teaches. */
    @Transactional(readOnly = true)
    public List<CourseDto> getCoursesTaughtBy(String facultyEmail) {
        Employee faculty = findFaculty(facultyEmail);
        return facultyCourseRepository.findByFaculty_IdOrderByCourse_CourseCodeAsc(faculty.getId())
                .stream()
                .map(fc -> CourseDto.from(fc.getCourse()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StudentDto> getAllStudents() {
        return studentRepository.findAllByOrderByRollNumberAsc()
                .stream()
                .map(StudentDto::from)
                .toList();
    }

    /** TAs of all courses this faculty teaches. */
    @Transactional(readOnly = true)
    public List<TaDto> getTasForFaculty(String facultyEmail) {
        Employee faculty = findFaculty(facultyEmail);
        List<Integer> courseIds = facultyCourseRepository
                .findByFaculty_IdOrderByCourse_CourseCodeAsc(faculty.getId())
                .stream()
                .map(fc -> fc.getCourse().getId())
                .toList();
        if (courseIds.isEmpty()) {
            return List.of();
        }
        return courseTaRepository.findByCourse_IdInOrderByCourse_CourseCodeAsc(courseIds)
                .stream()
                .map(TaDto::from)
                .toList();
    }

    /** Register a student as TA of a course. Each check below is one business rule. */
    @Transactional
    public TaDto registerTa(String facultyEmail, AssignTaRequest request) {
        Employee faculty = findFaculty(facultyEmail);

        // Rule 2: course must exist (404)
        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> ApiException.notFound(
                        "Course with id " + request.courseId() + " does not exist."));

        // Rule 3: faculty must teach the course (403)
        if (!facultyCourseRepository.existsByFaculty_IdAndCourse_Id(faculty.getId(), course.getId())) {
            throw ApiException.forbidden(
                    "You do not teach " + course.getCourseCode() + ", so you cannot assign a TA to it.");
        }

        // Rule 2: student must exist (404)
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> ApiException.notFound(
                        "Student with id " + request.studentId() + " does not exist."));

        // Rule 4: not already a TA of this course (409)
        if (courseTaRepository.existsByCourse_IdAndStudent_Id(course.getId(), student.getId())) {
            throw ApiException.conflict(
                    student.getFullName() + " is already a TA for " + course.getCourseCode() + ".");
        }

        // Rule 5: enrolled students cannot TA the same course (400)
        if (studentCourseRepository.existsByStudent_IdAndCourse_Id(student.getId(), course.getId())) {
            throw ApiException.badRequest(
                    student.getFullName() + " is enrolled in " + course.getCourseCode()
                            + " and cannot be a TA for the same course.");
        }

        // Rule 6: at most MAX_COURSES_PER_TA courses in total (400)
        long currentTaCount = courseTaRepository.countByStudent_Id(student.getId());
        if (currentTaCount >= MAX_COURSES_PER_TA) {
            throw ApiException.badRequest(
                    student.getFullName() + " is already a TA for " + currentTaCount
                            + " courses (the maximum is " + MAX_COURSES_PER_TA + ").");
        }

        CourseTa saved = courseTaRepository.save(new CourseTa(course, student));
        return TaDto.from(saved);
    }

    /** Rule 7: a faculty can remove only TAs of their own courses (403). */
    @Transactional
    public void removeTaAsFaculty(String facultyEmail, Integer taId) {
        Employee faculty = findFaculty(facultyEmail);
        CourseTa ta = findTa(taId);
        if (!facultyCourseRepository.existsByFaculty_IdAndCourse_Id(faculty.getId(), ta.getCourse().getId())) {
            throw ApiException.forbidden("You can only remove TAs of courses you teach.");
        }
        courseTaRepository.delete(ta);
    }

    // ---------- Admin ----------

    @Transactional(readOnly = true)
    public List<TaDto> getAllTas() {
        return courseTaRepository.findAllByOrderByCourse_CourseCodeAsc()
                .stream()
                .map(TaDto::from)
                .toList();
    }

    @Transactional
    public void removeTaAsAdmin(Integer taId) {
        courseTaRepository.delete(findTa(taId));
    }

    // ---------- Helpers ----------

    private Employee findFaculty(String email) {
        return employeeRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> ApiException.forbidden("Your account is not registered as faculty."));
    }

    private CourseTa findTa(Integer taId) {
        return courseTaRepository.findById(taId)
                .orElseThrow(() -> ApiException.notFound("TA allocation with id " + taId + " does not exist."));
    }
}
