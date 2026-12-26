package backend.model.services.rewardLogic;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FilterRewardsFactory {

    private final Map<FilterRewardsType, FilterRewardsStrategy> strategyMap;

    public FilterRewardsFactory(
            FilterRewardsBasicImpl basicStrategy,
            FilterRewardsByStockAscOnlyInStock byStockAscOnlyInStockStrategy) {

        strategyMap = Map.of(
                FilterRewardsType.CREATION_DATE_DESC, basicStrategy,
                FilterRewardsType.CREATION_DATE_ASC, basicStrategy,
                FilterRewardsType.POINTS_COST_DESC, basicStrategy,
                FilterRewardsType.POINTS_COST_ASC, basicStrategy,
                FilterRewardsType.STOCK_DESC, basicStrategy,
                FilterRewardsType.STOCK_ASC, basicStrategy,
                FilterRewardsType.STOCK_ASC_ONLY_IN_STOCK, byStockAscOnlyInStockStrategy
        );
    }

    public FilterRewardsStrategy getStrategy(FilterRewardsType type) {
        return strategyMap.get(type);
    }

}
