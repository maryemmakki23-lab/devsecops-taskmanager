package com.example.taskmanager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock TaskRepository repo;
    @InjectMocks TaskService service;

    @Test void createSavesTask() {
        Task t = new Task(); t.setTitle("A");
        when(repo.save(t)).thenReturn(t);
        assertEquals("A", service.create(t).getTitle());
    }
    @Test void findByIdThrowsWhenMissing() {
        when(repo.findById(1L)).thenReturn(java.util.Optional.empty());
        assertThrows(NoSuchElementException.class, () -> service.findById(1L));
    }
    @Test void deleteRemovesTask() {
        Task t = new Task();
        when(repo.findById(1L)).thenReturn(java.util.Optional.of(t));
        service.delete(1L);
        verify(repo).delete(t);
    }
}