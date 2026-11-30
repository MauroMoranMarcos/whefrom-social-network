package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PointsRegister {

    private Long id;
    private Long pointsGiven;
    private LocalDateTime date;
    private User user;
    private Follow follow;
    private ImageLike imageLike;
    private TagLike tagLike;
    private Comment comment;

    protected PointsRegister() {
    }

    public static PointsRegister createNewFollowPointsRegister(Long pointsGiven, User user, Follow follow) {
        return new PointsRegister(pointsGiven, user, follow, null, null, null);
    }

    public static PointsRegister createNewImageLikePointsRegister(Long pointsGiven, User user, ImageLike imageLike) {
        return new PointsRegister(pointsGiven, user, null, imageLike, null, null);
    }

    public static PointsRegister createNewTagLikePointsRegister(Long pointsGiven, User user, TagLike tagLike) {
        return new PointsRegister(pointsGiven, user, null, null, tagLike, null);
    }

    public static PointsRegister createNewCommentPointsRegister(Long pointsGiven, User user, Comment comment) {
        return new PointsRegister(pointsGiven, user, null, null, null, comment);
    }

    private PointsRegister(Long pointsGiven, User user, Follow follow, ImageLike imageLike,
                          TagLike tagLike, Comment comment) {
        this.pointsGiven = pointsGiven;
        this.user = user;
        this.follow = follow;
        this.imageLike = imageLike;
        this.tagLike = tagLike;
        this.comment = comment;
        this.date = LocalDateTime.now();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    private void setId(Long id) {
        this.id = id;
    }

    public Long getPointsGiven() {
        return pointsGiven;
    }

    private void setPointsGiven(Long pointsGiven) {
        this.pointsGiven = pointsGiven;
    }

    public LocalDateTime getDate() {
        return date;
    }

    private void setDate(LocalDateTime date) {
        this.date = date;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")
    public User getUser() {
        return user;
    }

    private void setUser(User user) {
        this.user = user;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "followId")
    public Follow getFollow() {
        return follow;
    }

    private void setFollow(Follow follow) {
        this.follow = follow;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "imgLikeId")
    public ImageLike getImageLike() {
        return imageLike;
    }

    private void setImageLike(ImageLike imageLike) {
        this.imageLike = imageLike;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "tagLikeId")
    public TagLike getTagLike() {
        return tagLike;
    }

    private void setTagLike(TagLike tagLike) {
        this.tagLike = tagLike;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "commentId")
    public Comment getComment() {
        return comment;
    }

    private void setComment(Comment comment) {
        this.comment = comment;
    }
}
