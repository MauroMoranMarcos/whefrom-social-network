package backend.model.daos;

import backend.model.entities.User;
import org.springframework.data.domain.Slice;

public interface CustomizedRewardClaimedDao {

    Slice<User> findUsersThatClaimedReward(Long rewardId, int page, int size);

}
