package app;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {

    public static void main(String[] args) {

        int productNo;
        String name;
        int quantity;
        BigDecimal price;
        int days;

        BigDecimal total;
        BigDecimal perDay;

        productNo = 1;
        name = "smartphone";
        quantity = 50;
        price = new BigDecimal("243.0682");
        days = 5;

        total = price.multiply(BigDecimal.valueOf(quantity));
        perDay = total.divide(BigDecimal.valueOf(days), 2, RoundingMode.HALF_UP);

        print(productNo, name, days, total, perDay);

        productNo = 2;
        name = "laptop";
        quantity = 35;
        price = new BigDecimal("299.6242");
        days = 7;

        total = price.multiply(BigDecimal.valueOf(quantity));
        perDay = total.divide(BigDecimal.valueOf(days), 2, RoundingMode.HALF_UP);

        print(productNo, name, days, total, perDay);
    }

    public static void print(int productNo, String name, int days,
                             BigDecimal total, BigDecimal perDay) {

        System.out.printf("Product No %d: %s,\n", productNo, name);
        System.out.printf("total sales for %d days is EUR %s,\n",
                days, format(total));
        System.out.printf("sales by day is EUR %s.\n\n",
                format(perDay));
    }

    public static String format(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP)
                .toString()
                .replace('.', ',');
    }
}