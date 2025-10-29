package user.repository;

import user.model.CustomerDiscount;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CustomerDiscountRepositoryImpl implements CustomerDiscountRepository {

    Map<Long, CustomerDiscount>  customerDiscounter = new HashMap<>();

    public CustomerDiscountRepositoryImpl() {

        customerDiscounter.put(1L, new CustomerDiscount(1, 10));
        customerDiscounter.put(2L, new CustomerDiscount(1, 5));
        customerDiscounter.put(3L, new CustomerDiscount(1, 2));
    }


    @Override
    public Optional<CustomerDiscount> findById(long customerId) {
        return Optional.empty();
    }
}
