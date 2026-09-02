package com.zest.product.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ProductAuditService {
    private static final Logger log = LoggerFactory.getLogger(ProductAuditService.class);

    @Async
    public void recordAsync(String action, Long productId, String username) {
        log.info("ASYNC AUDIT action={} productId={} user={}", action, productId, username);
    }
}
