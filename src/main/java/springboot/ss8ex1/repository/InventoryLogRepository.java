package springboot.ss8ex1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import springboot.ss8ex1.entity.InventoryLog;

@Repository
public interface InventoryLogRepository
        extends JpaRepository<InventoryLog, Long> {
}