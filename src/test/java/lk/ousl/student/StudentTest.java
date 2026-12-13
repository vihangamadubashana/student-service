package lk.ousl.student;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StudentTest {

    @Test
    void gettersAndSettersWork() {
        Student s = new Student();
        s.setId(1L);
        s.setName("Nimal");
        s.setEmail("nimal@ousl.lk");
        s.setCourse("SE");
        assertEquals(1L, s.getId());
        assertEquals("Nimal", s.getName());
        assertEquals("nimal@ousl.lk", s.getEmail());
        assertEquals("SE", s.getCourse());
    }

    @Test
    void constructorSetsFields() {
        Student s = new Student("Kamal", "kamal@ousl.lk", "IT");
        assertEquals("Kamal", s.getName());
        assertEquals("kamal@ousl.lk", s.getEmail());
        assertEquals("IT", s.getCourse());
    }
}
