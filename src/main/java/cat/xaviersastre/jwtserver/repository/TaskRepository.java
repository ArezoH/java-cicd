package cat.xaviersastre.jwtserver.repository;

import cat.xaviersastre.jwtserver.model.Task;
import cat.xaviersastre.jwtserver.model.User;
import cat.xaviersastre.jwtserver.model.enums.TaskPriority;
import cat.xaviersastre.jwtserver.model.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserOrderByCreatedAtDesc(User user);

    Optional<Task> findByIdAndUser(Long id, User user);

    List<Task> findByUserAndStatus(User user, TaskStatus status);

    List<Task> findByUserAndPriority(User user, TaskPriority priority);

    List<Task> findByUserAndCompleted(User user, boolean completed);
}