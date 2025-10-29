package user.repository;

import user.model.CustomerDiscount;

import java.util.Optional;

public interface  Loyalityrepository {

    Optional <CustomerDiscount> findById(long id);
    
}
