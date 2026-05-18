package com.re.session4_bai2.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class OrderRequest {
    private String customerName;
    private String address;
    private String productId;
    private int quantity;
}
