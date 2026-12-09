package com.techmatrix18.repository;

import com.techmatrix18.model.IdempotencyKeys;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing idempotency keys in the database.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @since 09.12.2026
 * @version 0.0.1
 */

@Repository
public interface IdempotencyKeysRepository extends ReactiveCrudRepository<IdempotencyKeys, String> {
}

