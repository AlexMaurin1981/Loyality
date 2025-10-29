package user.model;

public class CustomerDiscount {
    private long customerId ;
    private int percentDiscount;

    public CustomerDiscount(long customerId, int percentDiscount) {
        this.customerId = customerId;
        this.percentDiscount = percentDiscount;
    }

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public int getPercentDiscount() {
        return percentDiscount;
    }

    public void setPercentDiscount(int percentDiscount) {
        this.percentDiscount = percentDiscount;
    }
}
