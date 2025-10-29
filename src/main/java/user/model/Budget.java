package user.model;

import java.util.List;

public class Budget {

  private   List<Sale> saleList;

    public Budget(List<Sale> saleList) {
        this.saleList = saleList;
    }
}
