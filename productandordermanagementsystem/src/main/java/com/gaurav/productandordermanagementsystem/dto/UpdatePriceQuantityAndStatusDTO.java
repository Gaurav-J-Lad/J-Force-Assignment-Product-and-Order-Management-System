package com.gaurav.productandordermanagementsystem.dto;

import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
public class UpdatePriceQuantityAndStatusDTO {
    private Integer price;
    private Integer quantity;
    private String status;
}
