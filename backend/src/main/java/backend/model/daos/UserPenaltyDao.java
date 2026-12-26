package backend.model.daos;

import backend.model.entities.User;
import backend.model.entities.UserPenalty;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface UserPenaltyDao extends PagingAndSortingRepository<UserPenalty, Long> {

    Optional<UserPenalty> findByUser(User user);
    
}
