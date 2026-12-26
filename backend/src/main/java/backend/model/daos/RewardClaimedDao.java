package backend.model.daos;

import backend.model.entities.Reward;
import backend.model.entities.RewardClaimed;
import backend.model.entities.User;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface RewardClaimedDao extends PagingAndSortingRepository<RewardClaimed, Long>, CustomizedRewardClaimedDao {

    boolean existsByUserAndReward(User user, Reward reward);

}
