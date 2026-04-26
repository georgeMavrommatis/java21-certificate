package test.innerclass;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class LocalInnerClassOrder {

  private Map<Integer, String> items = new HashMap<>();

  public void manageTax(final String saleLocation){
      class OrderTaxManager{
          private BigDecimal finalRate(String s){
              //do smthing
              return null;
          }
      }

      OrderTaxManager orderTaxManager = new OrderTaxManager();
      orderTaxManager.finalRate("");
  }
}
