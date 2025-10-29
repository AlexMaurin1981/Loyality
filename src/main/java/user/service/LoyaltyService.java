package user.service;

import user.model.Budget;
import user.model.Sale;

import java.util.List;

public interface LoyaltyService {

    Budget newLoyaltySystem(long customerId, List<Sale> saleList);
}
