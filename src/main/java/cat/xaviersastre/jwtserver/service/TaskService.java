package cat.xaviersastre.jwtserver.service;

import cat.xaviersastre.jwtserver.dto.TaskRequest;
import cat.xaviersastre.jwtserver.dto.TaskResponse;
import cat.xaviersastre.jwtserver.model.Task;
import cat.xaviersastre.jwtserver.model.User;
import cat.xaviersastre.jwtserver.model.enums.TaskStatus;
import cat.xaviersastre.jwtserver.repository.TaskRepository;
import cat.xaviersastre.jwtserver.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    /**
     * Get the currently authenticated user
     */
    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * Create a new task for the authenticated user
     */
    public TaskResponse createTask(TaskRequest request) {
        User user = getAuthenticatedUser();

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setCompleted(false);
        task.setUser(user);

        Task savedTask = taskRepository.save(task);
        return convertToTaskResponse(savedTask);
    }

    /**
     * Get all tasks for the authenticated user
     */
    public List<TaskResponse> getAllTasks() {
        User user = getAuthenticatedUser();
        return taskRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(this::convertToTaskResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get a specific task by ID (only if owned by authenticated user)
     */
    public TaskResponse getTaskById(Long id) {
        User user = getAuthenticatedUser();
        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Task not found or not owned by user"));
        return convertToTaskResponse(task);
    }

    /**
     * Update a task (only if owned by authenticated user)
     */
    public TaskResponse updateTask(Long id, TaskRequest request) {
        User user = getAuthenticatedUser();
        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Task not found or not owned by user"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        // If status is DONE, mark as completed
        if (request.getStatus() == TaskStatus.DONE) {
            task.setCompleted(true);
        }

        Task updatedTask = taskRepository.save(task);
        return convertToTaskResponse(updatedTask);
    }

    /**
     * Delete a task (only if owned by authenticated user)
     */
    public void deleteTask(Long id) {
        User user = getAuthenticatedUser();
        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Task not found or not owned by user"));
        taskRepository.delete(task);
    }

    /**
     * Mark a task as complete (only if owned by authenticated user)
     */
    public TaskResponse completeTask(Long id) {
        User user = getAuthenticatedUser();
        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Task not found or not owned by user"));

        task.setCompleted(true);
        task.setStatus(TaskStatus.DONE);

        Task updatedTask = taskRepository.save(task);
        return convertToTaskResponse(updatedTask);
    }

    /**
     * Convert Task entity to TaskResponse DTO
     */
    private TaskResponse convertToTaskResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.isCompleted(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}