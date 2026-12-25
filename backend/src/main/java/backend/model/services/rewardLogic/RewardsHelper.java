package backend.model.services.rewardLogic;

import backend.model.daos.RewardClaimedDao;
import backend.model.entities.*;
import backend.model.exceptions.HiddenImageException;
import backend.model.exceptions.InstanceNotFoundException;
import backend.model.exceptions.PermissionException;
import backend.model.services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RewardsHelper {

    @Autowired
    private ImageService imageService;

    @Autowired
    protected RewardClaimedDao rewardClaimedDao;

    public Boolean userHasEnoughPublicationsFromBrand(User user, Reward reward)
            throws PermissionException, InstanceNotFoundException, HiddenImageException {

        Long numPublications = 0L;

        List<Image> images = imageService.findImagesByUserId(user.getId(), user.getId(), 0, 100000).getItems();

        for (Image image : images) {
            if (!image.getHidden()) {
                List<Tag> tags = imageService.findImageTags(image.getId(), user.getId());

                for (Tag tag : tags) {
                    if (tag.getBrand() == reward.getBrand()) {
                        numPublications += 1L;
                        break;
                    }
                }
            }
        }

        return numPublications >= reward.getPublicationsNeeded();

    }

}
