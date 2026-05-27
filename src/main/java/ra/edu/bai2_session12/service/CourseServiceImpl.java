package ra.edu.bai2_session12.service;

import ra.edu.bai2_session12.model.Course;
import ra.edu.bai2_session12.repository.CourseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Logger logger = LoggerFactory.getLogger(CourseServiceImpl.class);

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public List<Course> getAllCourses() {
        logger.info("Lay tat ca khoa hoc");
        return courseRepository.findAll();
    }

    @Override
    public Optional<Course> getCourseById(Long id) {
        Optional<Course> course = courseRepository.findById(id);
        if (course.isEmpty()) {
            logger.warn("Khong tim thay khoa hoc voi ID: {}", id);
        } else {
            logger.info("Tim thay khoa hoc voi ID: {}", id);
        }
        return course;
    }

    @Override
    public Course createCourse(Course course) {
        Course savedCourse = courseRepository.save(course);
        logger.info("Tao moi khoa hoc thanh cong: ID={}, Name={}",
                savedCourse.getId(), savedCourse.getCourseName());
        return savedCourse;
    }

    @Override
    public Optional<Course> updateCourse(Long id, Course course) {
        Optional<Course> existingCourse = courseRepository.findById(id);
        if (existingCourse.isEmpty()) {
            logger.warn("Khong the cap nhat - Khong tim thay khoa hoc voi ID: {}", id);
            return Optional.empty();
        }

        course.setId(id);
        Course updatedCourse = courseRepository.update(course);
        logger.info("Cap nhat khoa hoc thanh cong: ID={}, Name={}",
                updatedCourse.getId(), updatedCourse.getCourseName());
        return Optional.of(updatedCourse);
    }

    @Override
    public boolean deleteCourse(Long id) {
        Optional<Course> existingCourse = courseRepository.findById(id);
        if (existingCourse.isEmpty()) {
            logger.warn("Khong the xoa - Khong tim thay khoa hoc voi ID: {}", id);
            return false;
        }

        boolean deleted = courseRepository.deleteById(id);
        if (deleted) {
            logger.info("Xoa khoa hoc thanh cong: ID={}, Name={}",
                    id, existingCourse.get().getCourseName());
        }
        return deleted;
    }
}