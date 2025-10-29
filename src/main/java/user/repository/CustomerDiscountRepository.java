package user.repository;

import user.model.CustomerDiscount;

import java.util.Optional;

public interface CustomerDiscountRepository {
  Optional <CustomerDiscount> findById(long customerId);
}
