package backend.model.services.rewardLogic;

import backend.model.entities.Reward;
import backend.model.entities.User;
import backend.model.exceptions.HiddenImageException;
import backend.model.exceptions.InstanceNotFoundException;
import backend.model.exceptions.PermissionException;
import backend.model.services.Block;
import org.springframework.data.domain.Slice;

public interface FilterRewardsStrategy {

    Block<Reward> findRewards(Slice<Reward> slice, User userLogged, Boolean showOnlyClaimable, int page, int size)
            throws PermissionException, InstanceNotFoundException, HiddenImageException;

}
