package training.shop;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderRequest submit(@RequestBody OrderRequest request) {
        return service.submit(request);
    }

    @ExceptionHandler(OrderRejectedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> reject(OrderRejectedException exception) {
        return Map.of("message", exception.getMessage());
    }
}
