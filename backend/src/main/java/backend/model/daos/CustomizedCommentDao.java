package backend.model.daos;

import backend.model.entities.Comment;
import org.springframework.data.domain.Slice;

public interface CustomizedCommentDao {

    Slice<Comment> findCommentsByImage(Long imageId, int page, int size);

    Slice<Comment> findCommentAnswers(Long commentId, int page, int size);

}
