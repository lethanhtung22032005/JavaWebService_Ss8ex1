package springboot.ss8ex1.aop;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import springboot.ss8ex1.entity.InventoryLog;
import springboot.ss8ex1.repository.InventoryLogRepository;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("""
        execution(* *.service.*.stockIn(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail(
                        "Quantity changed: " + quantity
                )
                .build();

        inventoryLogRepository.save(log);
    }

    @AfterReturning("""
        execution(* *.service.*.stockOut(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail(
                        "Quantity changed: " + quantity
                )
                .build();

        inventoryLogRepository.save(log);
    }
}