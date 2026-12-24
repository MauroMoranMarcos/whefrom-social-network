package backend.model.services.rewardLogic;

import backend.model.entities.Reward;
import backend.model.entities.User;
import backend.model.services.Block;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class FilterRewardsByStockAscOnlyInStock implements FilterRewardsStrategy {

    @Autowired
    private RewardsHelper rewardsHelper;

    @Override
    public Block<Reward> findRewards(Slice<Reward> slice, User userLogged, Boolean showOnlyClaimable, int page, int size) {

        if (userLogged == null) {
            return new Block<>(slice.getContent(), slice.hasNext());
        }

        List<Reward> rewards = slice.getContent();

        List<Reward> rewardsFiltered = new ArrayList<>();

        for (Reward reward : rewards) {
            if (reward.getEndDate().isAfter(LocalDate.now().minusDays(1))
                    && !rewardsHelper.rewardClaimedDao.existsByUserAndReward(userLogged, reward)) {
                rewardsFiltered.add(reward);
            }

            if (rewardsFiltered.size() > 10) {
                break;
            }
        }

        Slice<Reward> sliceModified = new SliceImpl<>(rewardsFiltered, PageRequest.of(page, size), slice.hasNext());

        return new Block<>(sliceModified.getContent(), slice.hasNext());

    }

}
