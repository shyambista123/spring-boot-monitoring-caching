package com.example.monitoringcaching.actuator;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomHealthCheck  implements HealthIndicator {
    @Override
    public Health getHealth(boolean includeDetails) {
        return HealthIndicator.super.getHealth(includeDetails);
    }

    @Override
    public Health health() {

        boolean isBankServiceHealthy = checkBankService();
        boolean isAccountServiceHealthy = checkAccountService();

        return Health.unknown()
                .withDetail("BankService", isBankServiceHealthy ? "Available" : "Unavailable")
                .withDetail("AccountService", isAccountServiceHealthy ? "Available" : "Unavailable")
                .build();
    }

    private boolean checkBankService(){
        return false;
    }

    private boolean checkAccountService(){
        return true;
    }
}
