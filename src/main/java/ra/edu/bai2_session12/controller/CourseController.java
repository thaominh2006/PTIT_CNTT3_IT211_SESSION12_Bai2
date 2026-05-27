package ra.edu.bai2_session12.controller;

import ra.edu.bai2_session12.model.Course;
import ra.edu.bai2_session12.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger logger = LoggerFactory.getLogger(CourseController.class);

    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        logger.info("REQUEST: GET /api/courses - Lay tat ca khoa hoc");
        try {
            List<Course> courses = courseService.getAllCourses();
            return ResponseEntity.ok(courses);
        } catch (RuntimeException e) {
            logger.error("Loi khi lay danh sach khoa hoc: {}", e.getMessage());
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        logger.info("REQUEST: GET /api/courses/{} - Lay khoa hoc theo ID", id);
        try {
            return courseService.getCourseById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            logger.error("Loi khi lay khoa hoc ID {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        logger.info("REQUEST: POST /api/courses - Tao khoa hoc moi: {}", course.getCourseName());
        try {
            if (course.getCourseName() == null || course.getInstructor() == null) {
                logger.warn("Du lieu khong hop le: courseName hoac instructor bi null");
                return ResponseEntity.badRequest().build();
            }
            Course created = courseService.createCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            logger.error("Loi khi tao khoa hoc: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        logger.info("REQUEST: PUT /api/courses/{} - Cap nhat khoa hoc", id);
        try {
            return courseService.updateCourse(id, course)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            logger.error("Loi khi cap nhat khoa hoc ID {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        logger.info("REQUEST: DELETE /api/courses/{} - Xoa khoa hoc", id);
        try {
            if (courseService.deleteCourse(id)) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (RuntimeException e) {
            logger.error("Loi khi xoa khoa hoc ID {}: {}", id, e.getMessage());
            throw e;
        }
    }
}