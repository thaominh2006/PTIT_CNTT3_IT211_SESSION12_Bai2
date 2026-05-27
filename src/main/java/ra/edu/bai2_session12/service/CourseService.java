package ra.edu.bai2_session12.service;

import ra.edu.bai2_session12.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseService {
    List<Course> getAllCourses();
    Optional<Course> getCourseById(Long id);
    Course createCourse(Course course);
    Optional<Course> updateCourse(Long id, Course course);
    boolean deleteCourse(Long id);
}