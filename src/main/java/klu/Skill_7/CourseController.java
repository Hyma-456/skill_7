package klu.Skill_7;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService cs;

    // Constructor Injection
    public CourseController(CourseService courseService) {
        this.cs = courseService;
    }

    // CREATE Course
    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course) {
        return cs.addCourse(course);
    }

    // READ ALL Courses
    @GetMapping("/display")
    public List<Course> getAllCourses() {
        return cs.getallCourses();
    }
 // READ Course By ID
    @GetMapping("/byid/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return cs.getCourseById(id).orElse(null);
    }
    // UPDATE Course
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id,
                                          @RequestBody Course course) {
        Course updated = cs.updateCourse(id, course);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Course not found");
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE Course
    @DeleteMapping("/del/{id}")
    public String deleteCourse(@PathVariable Long id) {
        boolean deleted = cs.deleteCourse(id);
        return deleted ? "Course deleted successfully" : "Course not found";
    }

    // SEARCH by Title
    @GetMapping("/search/{title}")
    public List<Course> searchCourses(@PathVariable String title) {
        return cs.searchCourses(title);
    }
}