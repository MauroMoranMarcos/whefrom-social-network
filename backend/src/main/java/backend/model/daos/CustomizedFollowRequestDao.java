package backend.model.daos;

import backend.model.entities.User;
import org.springframework.data.domain.Slice;

public interface CustomizedFollowRequestDao {

    Slice<User> findFollowRequests(Long userId, int page, int size);

}
