package ru.chamortsev.data.service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.chamortsev.data.service.data.Student;
import ru.chamortsev.data.service.data.StudentRepository;
import ru.chamortsev.data.service.data.UserEvent;
import ru.chamortsev.data.service.data.UserEventRepository;
import ru.chamortsev.data.api.StudentDataApi;
import ru.chamortsev.data.model.StudentDataCreateRequest;
import ru.chamortsev.data.model.StudentDataResponse;

import java.time.OffsetDateTime;

@RestController
public class StudentController implements StudentDataApi {

    private final StudentRepository studentRepository;
    private final UserEventRepository userEventRepository;

    // Конструктор вместо @RequiredArgsConstructor почему-то перестал работать.
    public StudentController(StudentRepository studentRepository, UserEventRepository userEventRepository) {
        this.studentRepository = studentRepository;
        this.userEventRepository = userEventRepository;
    }

    @Override
    public ResponseEntity<StudentDataResponse> createStudentDataInData(StudentDataCreateRequest request) {
        // Create event
        UserEvent event = new UserEvent();
        event.setEventType("STUDENT_CREATED");
        event.setEventTime(OffsetDateTime.now());
        userEventRepository.save(event);

        // Create student
        Student student = new Student();
        student.setName(request.getFullName());
        student.setPassport(request.getPassport());
        studentRepository.save(student);

        StudentDataResponse response = new StudentDataResponse();
        response.setId(student.getId());
        response.setFullName(student.getName());
        response.setPassport(student.getPassport());

        return ResponseEntity.status(201).body(response);
    }

    @Override
    public ResponseEntity<StudentDataResponse> getStudentDataByIdFromData(Long id) {
        // Create event
        UserEvent event = new UserEvent();
        event.setEventType("STUDENT_READ");
        event.setEventTime(OffsetDateTime.now());
        userEventRepository.save(event);

        Student student = studentRepository.findById(id).orElse(null);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        StudentDataResponse response = new StudentDataResponse();
        response.setId(student.getId());
        response.setFullName(student.getName());
        response.setPassport(student.getPassport());

        return ResponseEntity.status(200).body(response);
    }
}