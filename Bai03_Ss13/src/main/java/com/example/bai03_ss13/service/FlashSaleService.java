package com.example.bai03_ss13.service;

import com.example.bai03_ss13.model.FlashSaleOrder;
import com.example.bai03_ss13.model.FlashSaleProduct;
import com.example.bai03_ss13.repository.FlashSaleRepository;
import com.example.bai03_ss13.service.exception.FlashSaleBusyException;
import com.example.bai03_ss13.service.exception.FlashSaleClosedException;
import com.example.bai03_ss13.service.exception.OutOfStockException;
import jakarta.persistence.LockTimeoutException;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PessimisticLockException;
import org.hibernate.StaleObjectStateException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FlashSaleService {

    private final FlashSaleRepository flashSaleRepository;

    public FlashSaleService(FlashSaleRepository flashSaleRepository) {
        this.flashSaleRepository = flashSaleRepository;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public FlashSaleOrder checkout(Long productId, String buyerName, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng mua phải lớn hơn 0");
        }

        try {
            FlashSaleProduct product = flashSaleRepository.findProductByIdForUpdate(productId);
            if (product == null || Boolean.FALSE.equals(product.getFlashSaleActive())) {
                throw new FlashSaleClosedException("Flash Sale đã kết thúc hoặc sản phẩm không tồn tại");
            }
            if (product.getStock() < quantity) {
                throw new OutOfStockException("Hết hàng");
            }

            product.setStock(product.getStock() - quantity);

            FlashSaleOrder order = new FlashSaleOrder();
            order.setProduct(product);
            order.setBuyerName(buyerName);
            order.setQuantity(quantity);
            return flashSaleRepository.saveOrder(order);
        } catch (PessimisticLockException | LockTimeoutException | OptimisticLockException | StaleObjectStateException ex) {
            throw new FlashSaleBusyException("Hệ thống đang bận, vui lòng thử lại sau", ex);
        }
    }
}

