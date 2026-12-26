package backend.model.daos;

import backend.model.entities.User;
import backend.model.entities.UserSettings;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface UserSettingsDao extends PagingAndSortingRepository<UserSettings, Long> {

    Optional<UserSettings> findByUser(User user);

}
