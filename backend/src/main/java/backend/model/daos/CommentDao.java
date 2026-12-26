package backend.model.daos;

import backend.model.entities.Comment;
import backend.model.entities.Image;
import backend.model.entities.User;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CommentDao extends PagingAndSortingRepository<Comment, Long>, CustomizedCommentDao {

    Comment findByUserAndImage(User user, Image image);

    Long countByImage(Image image);

    Long countByCommentAnswered(Comment comment);

}
