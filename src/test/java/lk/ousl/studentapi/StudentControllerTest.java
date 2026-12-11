package lk.ousl.studentapi;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentRepository repo;

    @InjectMocks
    private StudentController controller;

    @Test
    void shouldReturnAllStudents() {
        when(repo.findAll()).thenReturn(List.of(new Student("Nimal", "nimal@example.com", "EEI6369")));

        List<Student> result = controller.all();

        assertEquals(1, result.size());
        assertEquals("Nimal", result.get(0).getName());
    }

    @Test
    void shouldCreateStudent() {
        Student input = new Student("Kamal", "kamal@example.com", "EEI6369");
        Student saved = new Student("Kamal", "kamal@example.com", "EEI6369");
        saved.setId(1L);
        when(repo.save(any(Student.class))).thenReturn(saved);

        Student result = controller.create(input);

        assertEquals(1L, result.getId());
        assertEquals("Kamal", result.getName());
    }

    @Test
    void shouldThrowNotFoundForMissingStudent() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(ResponseStatusException.class, () -> controller.one(99L));
        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
    }
}