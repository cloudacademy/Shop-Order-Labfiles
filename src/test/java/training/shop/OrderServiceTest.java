package training.shop;

import java.util.OptionalInt;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OrderServiceTest {
    private final OrderRepository repository = mock(OrderRepository.class);
    private final OrderService service = new OrderService(repository);

    @Test
    void savesValidRequest() {
        OrderRequest request = new OrderRequest(1, 3);
        when(repository.findAvailableStock(1)).thenReturn(OptionalInt.of(5));
        when(repository.save(request)).thenReturn(request);

        assertEquals(request, service.submit(request));
        verify(repository).save(request);
    }

    @Test
    void rejectsNonPositiveDaysWithoutSaving() {
        assertThrows(OrderRejectedException.class,
                () -> service.submit(new OrderRequest(1, 0)));
        verify(repository, never()).save(any());
    }

    @Test
    void rejectsUnknownProductWithoutSaving() {
        when(repository.findAvailableStock(99)).thenReturn(OptionalInt.empty());

        assertThrows(OrderRejectedException.class,
                () -> service.submit(new OrderRequest(99, 3)));
        verify(repository, never()).save(any());
    }
    @Test
    void rejectsRequestAboveStockWithoutSaving() {
        when(repository.findAvailableStock(1)).thenReturn(OptionalInt.of(5));

        OrderRejectedException rejection = assertThrows(OrderRejectedException.class,
                () -> service.submit(new OrderRequest(1, 6)));

        assertEquals("Requested quantity exceeds available stock.", rejection.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void savesRequestEqualToStock() {
        OrderRequest request = new OrderRequest(1, 5);
        when(repository.findAvailableStock(1)).thenReturn(OptionalInt.of(5));
        when(repository.save(request)).thenReturn(request);

        assertEquals(request, service.submit(request));
        verify(repository).save(request);
    }
}
