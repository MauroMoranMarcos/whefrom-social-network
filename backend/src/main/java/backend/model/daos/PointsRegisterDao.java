package backend.model.daos;

import backend.model.entities.PointsRegister;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PointsRegisterDao extends PagingAndSortingRepository<PointsRegister, Long> {

}
