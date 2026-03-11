import java.math.BigDecimal;

// Name: Your sharjeel khan
// Student ID: 70547
// Group: 2

public class task4 {
    public static void main(String[] args) {
        double priceBeforeVAT = 9.99;
        double priceAfterVAT = 9.99*1.23;
        double valueVAT = priceAfterVAT*1000;
        double value = priceBeforeVAT*1000;

        System.out.println("Price before VAT is: " + priceBeforeVAT);
        System.out.println("Price after VAT is: " + priceAfterVAT);
        System.out.println("Value before VAT is: " + value);
        System.out.println("Value after VAT is: " + valueVAT);

        BigDecimal pricebVAT = new BigDecimal("9.99");
        BigDecimal priceaVAT = new BigDecimal("12.28");

        System.out.println("");
        System.out.println("Big Decimal");
        System.out.println("Price before VAT is: " + pricebVAT);
        System.out.println("Price after VAT is: " + priceaVAT);
        System.out.println("Value before VAT is: " + (pricebVAT.multiply(new BigDecimal(1000))));
        System.out.println("Value after VAT is: " + (priceaVAT.multiply(new BigDecimal(1000))));




    }
}
