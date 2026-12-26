package backend.model.daos;

import backend.model.entities.User;
import org.springframework.data.domain.Slice;

public interface CustomizedVerificationRequestDao {

    Slice<User> findVerificationRequests(int page, int size);

}
