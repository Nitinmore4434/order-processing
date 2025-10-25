package com.itam.orderprocessing.scheduler;

import com.itam.orderprocessing.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderScheduler {
    private final OrderService service;
    private final Logger log = LoggerFactory.getLogger(OrderScheduler.class);

    public OrderScheduler(OrderService service) {
        this.service = service;
    }

    // runs every 5 minutes (300,000 ms)
    @Scheduled(fixedRate = 300_000)
    public void promotePendingOrders() {
        int count = service.promotePendingToProcessing();
        if (count > 0) {
            log.info("Promoted {} PENDING orders to PROCESSING", count);
        } else {
            log.debug("No PENDING orders to promote");
        }
    }
}
