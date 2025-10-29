package user.service;

import user.model.Budget;
import user.model.CustomerDiscount;
import user.model.Sale;
import user.repository.CustomerDiscountRepository;
import user.repository.Loyalityrepository;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LoyaltyServiceImpl implements LoyaltyService {

    private Loyalityrepository loyalityrepository;
    private CustomerDiscountRepository customerDiscountRepository;


    @Override
    public Budget newLoyaltySystem(long customerId, List<Sale> saleList) {

        if(customerId<=0){
            throw  new IllegalArgumentException("ID can not found" + customerId);
        }
        if(saleList.isEmpty()){
            throw  new IllegalArgumentException("List is empty " + saleList);
        }

        CustomerDiscount customerDiscount = customerDiscountRepository.findById(customerId).orElseThrow(()-> new IllegalArgumentException ("Discount not found"));
       BigDecimal discount =  BigDecimal.valueOf(customerDiscount.getPercentDiscount());

      //  List<BigDecimal> collect = saleList.stream().map(s -> s.getPrice().multiply(discount)).collect(Collectors.toList());

        for (Sale dis: saleList){
            dis.setTotalWithDiscounter(dis.getPrice().subtract(dis.getPrice().multiply(discount))) ;

        }
        return new Budget(saleList);
    }
}
