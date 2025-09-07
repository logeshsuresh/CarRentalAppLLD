package org.logesh.factories;

import org.logesh.enums.PricingType;
import org.logesh.strategies.pricing.DailyRatePricingStrategy;
import org.logesh.strategies.pricing.HourlyRatePricingStrategy;
import org.logesh.strategies.pricing.MonthlyRatePricingStrategy;
import org.logesh.strategies.pricing.PricingStrategy;

public class PricingStrategyFactory {

    public static PricingStrategy getPricingStrategy(PricingType pricingType) {
        switch (pricingType) {
            case PricingType.HOURLY -> new HourlyRatePricingStrategy();
            case PricingType.DAILY -> new DailyRatePricingStrategy();
            case PricingType.MONTHLY -> new MonthlyRatePricingStrategy();
        }
        throw new IllegalArgumentException("PricingType not found");
    }

}
