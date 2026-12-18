package es.us.dp1.g2_26_27.control_check_2.booking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/classrooms")
public class ClassroomController {

    ClassroomService classroomService;

    @Autowired
    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @GetMapping("/{classroomId}")
    public ResponseEntity<Classroom> findById(@PathVariable Integer classroomId) {
        return ResponseEntity.ok(classroomService.findById(classroomId));
    }

    // TODO: add the method that solves Test 4
}
