package backend.model.daos;

import backend.model.entities.Image;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ImageDao extends PagingAndSortingRepository<Image, Long>, CustomizedImageDao {
}
