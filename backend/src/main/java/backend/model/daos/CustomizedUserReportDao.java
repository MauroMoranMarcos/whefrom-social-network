package backend.model.daos;

import backend.model.entities.UserReport;
import org.springframework.data.domain.Slice;

public interface CustomizedUserReportDao {

    Slice<UserReport> find(int page, int size);

}
