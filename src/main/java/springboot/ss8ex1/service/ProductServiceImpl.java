package springboot.ss8ex1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import springboot.ss8ex1.entity.Product;
import springboot.ss8ex1.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Product not found");
        }
    }
    @Override
    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException(
                    "Not enough stock or product not found"
            );
        }
    }
    @Override
    public void deleteProduct(
            Long id,
            String username,
            String role
    ) {

        productRepository.deleteById(id);
    }
    @Override
    public String inspectInventory(
            String username,
            String role
    ) {

        List<Product> products = productRepository.findAll();

        int totalQuantity = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        double totalValue = products.stream()
                .mapToDouble(
                        p -> p.getQuantity() * p.getPrice()
                )
                .sum();

        return "Total quantity: "
                + totalQuantity
                + ", Total value: "
                + totalValue;
    }
}