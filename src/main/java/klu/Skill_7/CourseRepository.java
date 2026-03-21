package klu.Skill_7;

import java.util.List;
import klu.Skill_7.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCourseTitleContainingIgnoreCase(String courseTitle);
}