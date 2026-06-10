package org.example.capstone3.Service;

import org.example.capstone3.API.ApiException;
import org.example.capstone3.DTO.In.ChildDtoIn;
import org.example.capstone3.Models.Child;
import org.example.capstone3.Models.Parent;
import org.example.capstone3.Repository.ChildRepository;
import org.example.capstone3.Repository.ParentRepository;
import org.example.capstone3.Repository.TaskRewardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ChildServiceTest {

    @Mock
    private ChildRepository childRepository;

    @Mock
    private ParentRepository parentRepository;

    @Mock
    private TaskRewardRepository taskRewardRepository;

    @InjectMocks
    private ChildService childService;

    private Child child;
    private Parent parent;
    private ChildDtoIn childDtoIn;

    @BeforeEach
    void setUp() {
        parent = new Parent();
        parent.setId(1);
        parent.setFullName("Parent A");

        child = new Child();
        child.setId(1);
        child.setFullName("Ahmed");
        child.setEmail("ahmed@test.com");
        child.setAge(10);
        child.setParent(parent);

        childDtoIn = new ChildDtoIn();
        childDtoIn.setFullName("Ahmed");
        childDtoIn.setEmail("ahmed@test.com");
        childDtoIn.setAge(10);
        childDtoIn.setPassword("1234");
    }

    @Test
    @DisplayName("Should throw exception when adding child with non-existent parent")
    void shouldThrowExceptionWhenParentNotFound() {
        when(parentRepository.findParentById(99)).thenReturn(null);

        ApiException exception = assertThrows(ApiException.class,
                () -> childService.addChild(99, childDtoIn));

        assertEquals("Parent not found", exception.getMessage());
        verify(childRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should add child successfully")
    void shouldAddChildSuccessfully() {
        when(parentRepository.findParentById(1)).thenReturn(parent);

        childService.addChild(1, childDtoIn);

        verify(childRepository).save(any(Child.class));
    }

    
}
