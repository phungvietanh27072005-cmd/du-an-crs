// path: course-service/src/main/java/vn/edu/crs/course_service/repository/CourseRepository.java
package vn.edu.crs.course_service.repository;

import vn.edu.crs.course_service.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByTenMonHocIgnoreCase(String tenMonHoc);

    // Buoi 3: Tìm kiếm theo tên (không phân biệt hoa/thường, LIKE %keyword%)
    Page<Course> findByTenMonHocContainingIgnoreCase(String keyword, Pageable pageable);
}