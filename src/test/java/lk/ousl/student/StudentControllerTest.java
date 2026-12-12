package lk.ousl.student;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class StudentControllerTest {

    private final StudentRepository repository = mock(StudentRepository.class);
    private final StudentController controller = new StudentController(repository);

    @Test
    void findAllReturnsStudents() {
        when(repository.findAll()).thenReturn(List.of(new Student("Nimal", "nimal@ousl.lk", "SE")));
        assertEquals(1, controller.findAll().size());
    }

    @Test
    void findByIdReturnsNotFoundWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.NOT_FOUND, controller.findById(99L).getStatusCode());
    }

    @Test
    void createSavesStudent() {
        Student s = new Student("Kamal", "kamal@ousl.lk", "CS");
        when(repository.save(s)).thenReturn(s);
        assertEquals("Kamal", controller.create(s).getName());
    }

    @Test
    void updateChangesFields() {
        Student existing = new Student("Old", "old@ousl.lk", "X");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        ResponseEntity<Student> res = controller.update(1L, new Student("New", "new@ousl.lk", "Y"));
        assertEquals("New", res.getBody().getName());
    }

    @Test
    void deleteReturnsNoContent() {
        when(repository.existsById(1L)).thenReturn(true);
        assertEquals(HttpStatus.NO_CONTENT, controller.delete(1L).getStatusCode());
        verify(repository).deleteById(1L);
    }
}
