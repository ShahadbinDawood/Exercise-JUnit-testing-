package org.example.capstone3.Repository;

import org.example.capstone3.Models.Child;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;


import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ChildRepositoryTest {

    @Autowired
    private ChildRepository childRepository;

    private Child child;

    @BeforeEach
    void setUp() {
        child = new Child();
        child.setFullName("Ahmed");
        child.setEmail("ahmed@test.com");
        childRepository.save(child);
    }

    @Test
    @DisplayName("Should find child by ID")
    void shouldFindChildById() {
        Child found = childRepository.findChildById(child.getId());

        assertNotNull(found);
        assertEquals("Ahmed", found.getFullName());
    }

    @Test
    @DisplayName("Should return null when child ID does not exist")
    void shouldReturnNullWhenChildNotFound() {
        Child found = childRepository.findChildById(999);

        assertNull(found);
    }


}
