package backend.model.daos;

import backend.model.entities.User;
import backend.model.entities.VerificationRequest;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface VerificationRequestDao extends PagingAndSortingRepository<VerificationRequest, Long>, CustomizedVerificationRequestDao {

    boolean existsByBrand(User brand);

    Optional<VerificationRequest> findByBrand(User brand);

}
