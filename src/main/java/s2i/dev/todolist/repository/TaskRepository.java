package s2i.dev.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import s2i.dev.todolist.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
