package backend.model.daos;

import backend.model.entities.Image;
import backend.model.entities.ImageLike;
import backend.model.entities.User;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ImageLikeDao extends PagingAndSortingRepository<ImageLike, Long>, CustomizedImageLikeDao {

    boolean existsByUserAndImage(User user, Image image);

    ImageLike findByUserAndImage(User user, Image image);

    Long countByImage(Image image);

}
