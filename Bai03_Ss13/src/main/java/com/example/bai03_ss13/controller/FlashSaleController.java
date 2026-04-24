package com.example.bai03_ss13.controller;

import com.example.bai03_ss13.dto.FlashSaleCheckoutRequest;
import com.example.bai03_ss13.dto.FlashSaleCheckoutResponse;
import com.example.bai03_ss13.model.FlashSaleOrder;
import com.example.bai03_ss13.service.FlashSaleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/flash-sale")
public class FlashSaleController {

    private final FlashSaleService flashSaleService;

    public FlashSaleController(FlashSaleService flashSaleService) {
        this.flashSaleService = flashSaleService;
    }

    @PostMapping("/checkout")
    public FlashSaleCheckoutResponse checkout(@Valid @RequestBody FlashSaleCheckoutRequest request) {
        FlashSaleOrder order = flashSaleService.checkout(request.getProductId(), request.getBuyerName(), request.getQuantity());
        return new FlashSaleCheckoutResponse(order.getId(), "Đặt hàng thành công");
    }
}

