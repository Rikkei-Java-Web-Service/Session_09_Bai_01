package com.rikkei.bai1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);
        
        try {
            // ... logic
            logger.info("Thành công!");
        } catch (Exception e) {
            logger.error("Lỗi rồi!", e);
        }
    }
}
