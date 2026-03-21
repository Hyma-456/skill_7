package klu.Skill_7;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository cr;

    public CourseService(CourseRepository courseRepository) {
        this.cr = courseRepository;
    }

    // CREATE
    public Course addCourse(Course course) {
        return cr.save(course);
    }

    // READ ALL
    public List<Course> getallCourses() {
        return cr.findAll();
    }

    // READ BY ID
    public Optional<Course> getCourseById(Long id) {
        return cr.findById(id);
    }

    // UPDATE
    public Course updateCourse(Long id, Course newCourse) {
        return cr.findById(id).map(c -> {
            c.setCourseTitle(newCourse.getCourseTitle());
            c.setDuration(newCourse.getDuration());
            c.setFee(newCourse.getFee());
            return cr.save(c);
        }).orElse(null);
    }

    // DELETE
    public boolean deleteCourse(Long id) {
        if (cr.existsById(id)) {
            cr.deleteById(id);
            return true;
        }
        return false;
    }

    // SEARCH
    public List<Course> searchCourses(String title) {
        return cr.findByCourseTitleContainingIgnoreCase(title);
    }
}