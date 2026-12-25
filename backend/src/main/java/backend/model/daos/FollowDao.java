package backend.model.daos;

import backend.model.entities.Follow;
import backend.model.entities.User;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface FollowDao extends PagingAndSortingRepository<Follow, Long>, CustomizedFollowDao {

    Long countByUser(User user);

    Long countByFollowsUser(User user);

    boolean existsByUserAndFollowsUser(User user, User followsUser);

    Follow findByUserAndFollowsUser(User user, User followsUser);

}
