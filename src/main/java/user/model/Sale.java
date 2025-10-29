package user.model;

import java.math.BigDecimal;
import java.util.Objects;

public  class Sale {
    private long id;
    private final BigDecimal  price;
    private BigDecimal totalWithDiscounter;
   public Sale(long id, BigDecimal price, BigDecimal totalWithDiscounter) {
      this.id = id;
      this.price = price;
      this.totalWithDiscounter = totalWithDiscounter;
   }

   public long getId() {
      return id;
   }

   public void setId(long id) {
      this.id = id;
   }

   public BigDecimal getPrice() {
      return price;
   }


   public BigDecimal getTotalWithDiscounter() {
      return totalWithDiscounter;
   }

   public void setTotalWithDiscounter(BigDecimal totalWithDiscounter) {
      this.totalWithDiscounter = totalWithDiscounter;
   }

   @Override
   public String toString() {
      return "Sale{" +
              "id=" + id +
              ", price=" + price +
              ", totalWithDiscounter=" + totalWithDiscounter +
              '}';
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (!(o instanceof Sale)) return false;
      Sale sale = (Sale) o;
      return getId() == sale.getId() && Objects.equals(getPrice(), sale.getPrice()) && Objects.equals(getTotalWithDiscounter(), sale.getTotalWithDiscounter());
   }

   @Override
   public int hashCode() {
      return Objects.hash(getId(), getPrice(), getTotalWithDiscounter());
   }
}
