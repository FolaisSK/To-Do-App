package org.fola.data.repositories;

import org.fola.data.models.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TaskRepository extends MongoRepository {
    Optional<Task> findByTitle(String title);

}
