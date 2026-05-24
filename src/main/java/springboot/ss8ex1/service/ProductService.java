package springboot.ss8ex1.service;

public interface ProductService {

    void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    );

    void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    );

    void deleteProduct(
            Long id,
            String username,
            String role
    );

    String inspectInventory(
            String username,
            String role
    );
}