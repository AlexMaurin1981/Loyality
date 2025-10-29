package user.repository;

import user.model.CustomerDiscount;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LoyalityRepositoryImpl implements Loyalityrepository {


    @Override
    public Optional<CustomerDiscount> findById(long id) {

        return Optional.empty() ;
    }
}
