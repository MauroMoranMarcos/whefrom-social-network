package backend.model.daos;

import backend.model.entities.User;
import backend.model.entities.UserPoints;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface UserPointsDao extends PagingAndSortingRepository<UserPoints, Long> {

    Optional<UserPoints> findByUser(User user);

}
