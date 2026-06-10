package org.example.capstone3.Repository;

import org.example.capstone3.Models.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    private Category category;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setName("Health");
        categoryRepository.save(category);
    }

    @Test
    @DisplayName("Should find category by ID")
    void shouldFindCategoryById() {
        Category found = categoryRepository.findCategoryById(category.getId());

        assertNotNull(found);
        assertEquals("Health", found.getName());
    }

    @Test
    @DisplayName("Should find category by name")
    void shouldFindCategoryByName() {
        Category found = categoryRepository.findCategoryByName("Health");

        assertNotNull(found);
        assertEquals("Health", found.getName());
    }

    @Test
    @DisplayName("Should find category by name ignore case")
    void shouldFindCategoryByNameIgnoreCase() {
        Category found = categoryRepository.findCategoryByNameIgnoreCase("health");

        assertNotNull(found);
        assertEquals("Health", found.getName());
    }

    @Test
    @DisplayName("Should return null when category name does not exist")
    void shouldReturnNullWhenCategoryNameNotFound() {
        Category found = categoryRepository.findCategoryByName("NonExistent");

        assertNull(found);
    }


}
