package backend.model.daos;

import backend.model.entities.Image;
import backend.model.entities.ImageReport;
import backend.model.entities.User;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface ImageReportDao extends PagingAndSortingRepository<ImageReport, Long>, CustomizedImageReportDao {

    boolean existsByUserAndImageReported(User user, Image imageReported);

    ImageReport findByUserAndImageReported(User user, Image imageReported);

}
