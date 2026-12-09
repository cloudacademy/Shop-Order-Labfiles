package training.shop;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public OrderRequest submit(OrderRequest request) {
        if (request.quantity() <= 0) {
            throw new OrderRejectedException("Order quantity must be positive.");
        }

        int availableStock = repository.findAvailableStock(request.productId())
                .orElseThrow(() -> new OrderRejectedException("Product not found."));

        if (request.quantity() > availableStock) {
            throw new OrderRejectedException("Requested quantity exceeds available stock.");
        }

        return repository.save(request);
    }
}
