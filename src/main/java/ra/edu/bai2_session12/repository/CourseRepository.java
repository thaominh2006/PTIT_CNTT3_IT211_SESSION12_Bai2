package ra.edu.bai2_session12.repository;

import ra.edu.bai2_session12.model.Course;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Course save(Course course) {
        course.setId(idGenerator.getAndIncrement());
        courses.add(course);
        return course;
    }

    public Course update(Course course) {
        findById(course.getId()).ifPresent(existing -> {
            courses.remove(existing);
            courses.add(course);
        });
        return course;
    }

    public boolean deleteById(Long id) {
        return courses.removeIf(c -> c.getId().equals(id));
    }
}