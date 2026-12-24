package backend.model.services.rewardLogic;

import backend.model.entities.*;
import backend.model.exceptions.HiddenImageException;
import backend.model.exceptions.InstanceNotFoundException;
import backend.model.exceptions.PermissionException;
import backend.model.services.Block;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class FilterRewardsBasicImpl implements FilterRewardsStrategy {

    @Autowired
    private RewardsHelper rewardsHelper;

    @Override
    public Block<Reward> findRewards(Slice<Reward> slice, User userLogged, Boolean showOnlyClaimable, int page, int size) throws InstanceNotFoundException, HiddenImageException, PermissionException {

        List<Reward> rewards = slice.getContent();

        List<Reward> rewardsFiltered = new ArrayList<>();

        if (userLogged == null || !showOnlyClaimable) {
            return new Block<>(slice.getContent(), slice.hasNext());
        }

        for (Reward reward : rewards) {
            if ((userLogged.getUserPoints().getPoints() >= reward.getPointsCost())
                    && reward.getStock() > 0
                    && reward.getEndDate().isAfter(LocalDate.now().minusDays(1))
                    && !rewardsHelper.rewardClaimedDao.existsByUserAndReward(userLogged, reward)
                    && rewardsHelper.userHasEnoughPublicationsFromBrand(userLogged, reward)) {
                rewardsFiltered.add(reward);
            }
        }

        int start = Math.min(page * size, rewardsFiltered.size());

        int end = Math.min((page + 1) * size, rewardsFiltered.size());

        List<Reward> pagedRewards = rewardsFiltered.subList(start, end);

        boolean hasNext = end < rewardsFiltered.size();

        return new Block<>(pagedRewards, hasNext);

    }

}
