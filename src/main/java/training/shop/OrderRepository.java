package training.shop;

import java.util.Map;
import java.util.OptionalInt;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    private final Map<Integer, Integer> stock = Map.of(1, 5, 2, 15);
    private final Queue<OrderRequest> savedRequests = new ConcurrentLinkedQueue<>();

    public OptionalInt findAvailableStock(int productId) {
        Integer quantity = stock.get(productId);
        return quantity == null ? OptionalInt.empty() : OptionalInt.of(quantity);
    }

    public OrderRequest save(OrderRequest request) {
        savedRequests.add(request);
        return request;
    }
}
