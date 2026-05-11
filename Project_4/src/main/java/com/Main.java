package com;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    static void main() {
        String base_currency;
        String targeted_currency;
        BigDecimal given_amount;
        BigDecimal converted_amount;

        Scanner sc = new Scanner(System.in);
        ApiController api_controller = new ApiController();

        System.out.println("Enter your base currency? (USD-PKR-XXX)");
        base_currency = sc.next().toUpperCase();
        System.out.println("Enter your targeted currency? (USD-PKR-XXX)");
        targeted_currency = sc.next().toUpperCase();
        System.out.println("Enter Amount to convert: (100-1000-xxxx)");
        given_amount = BigDecimal.valueOf(sc.nextInt());
        sc.close();

        BigDecimal conversion_rate = api_controller.fetchApi(base_currency,targeted_currency).getConversion_rate();

        if(conversion_rate != null) {
            converted_amount = api_controller.convert_amount(given_amount, conversion_rate);
            System.out.printf("Given Amount: %.3f %S \n", given_amount, base_currency);
            System.out.printf("Converted Amount: %.3f %S", converted_amount, targeted_currency);
        }else{
            System.out.println("Error In Conversion Try Again");
        }

    }
}
