package backend.model.daos;

import backend.model.entities.ImageReport;
import org.springframework.data.domain.Slice;

public interface CustomizedImageReportDao {

    Slice<ImageReport> find(int page, int size);

}
