package com;

import java.math.BigDecimal;

public interface ApiMethods {
    ApiResponse fetchApi(String base , String targeted);
    BigDecimal convert_amount(BigDecimal given_amount , BigDecimal conversion_amount);
}
