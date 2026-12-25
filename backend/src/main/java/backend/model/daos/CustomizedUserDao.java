package backend.model.daos;

import backend.model.entities.User;
import org.springframework.data.domain.Slice;

public interface CustomizedUserDao {

    Slice<User> find(String text, Boolean onlyBrands, int page, int size);

}
