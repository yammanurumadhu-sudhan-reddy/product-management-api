package com.zest.product.dto.product;
import java.time.Instant;
public record ProductResponse(Long id, String productName, String createdBy, Instant createdOn,
                              String modifiedBy, Instant modifiedOn) {}
