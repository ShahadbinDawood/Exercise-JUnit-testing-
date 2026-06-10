package org.example.capstone3.Service;

import org.example.capstone3.API.ApiException;
import org.example.capstone3.DTO.In.CategoryDTOIn;
import org.example.capstone3.Models.Category;
import org.example.capstone3.Repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private CategoryService categoryService;

    private Category category;
    private CategoryDTOIn categoryDTOIn;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1);
        category.setName("Health");

        categoryDTOIn = new CategoryDTOIn();
        categoryDTOIn.setName("Health");
    }

    @Test
    @DisplayName("Should throw exception when adding duplicate category")
    void shouldThrowExceptionWhenAddingDuplicateCategory() {
        when(categoryRepository.findCategoryByName("Health")).thenReturn(category);

        ApiException exception = assertThrows(ApiException.class,
                () -> categoryService.addCategory(categoryDTOIn));

        assertEquals("Category already exists", exception.getMessage());
        verify(categoryRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should add category successfully when name is unique")
    void shouldAddCategorySuccessfully() {
        when(categoryRepository.findCategoryByName("Health")).thenReturn(null);
        when(modelMapper.map(categoryDTOIn, Category.class)).thenReturn(category);

        categoryService.addCategory(categoryDTOIn);

        verify(categoryRepository).save(category);
    }



    @Test
    @DisplayName("Should throw exception when deleting non-existent category")
    void shouldThrowExceptionWhenDeletingNonExistentCategory() {
        when(categoryRepository.findCategoryById(99)).thenReturn(null);

        ApiException exception = assertThrows(ApiException.class,
                () -> categoryService.deleteCategory(99));

        assertEquals("Category not found", exception.getMessage());
        verify(categoryRepository, never()).delete(any());
    }
}
