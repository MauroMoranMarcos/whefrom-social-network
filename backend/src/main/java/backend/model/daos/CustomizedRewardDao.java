package backend.model.daos;

import backend.model.entities.Reward;
import backend.model.services.rewardLogic.FilterRewardsType;
import org.springframework.data.domain.Slice;

public interface CustomizedRewardDao {

    Slice<Reward> find(Long brandId, Boolean sameBrand, FilterRewardsType filterType, int page, int size);

}
