package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Comment {

    private Long id;
    private String text;
    private LocalDateTime date;
    private User user;
    private Image image;
    private Long numAnswers;
    private Comment commentAnswered;

    protected Comment() {
    }

    public static Comment createNew(String text, User user, Image image) {
        return new Comment(text, user, image, null);
    }

    public static Comment createNewAnswer(String text, User user, Image image, Comment commentAnswered) {
        commentAnswered.addOneAnswer();
        return new Comment(text, user, image, commentAnswered);
    }

    private Comment(String text, User user, Image image, Comment commentAnswered) {
        this.text = text;
        this.user = user;
        this.image = image;
        this.commentAnswered = commentAnswered;
        this.numAnswers = 0L;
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

    public String getText() {
        return text;
    }

    private void setText(String text) {
        this.text = text;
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
    @JoinColumn(name = "imageId")
    public Image getImage() {
        return image;
    }

    private void setImage(Image image) {
        this.image = image;
    }

    public Long getNumAnswers() {
        return numAnswers;
    }

    private void setNumAnswers(Long numAnswers) {
        this.numAnswers = numAnswers;
    }

    private void addOneAnswer() {
        this.numAnswers++;
    }

    public void restOneAnswer() {
        this.numAnswers--;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "commentAnsweredId")
    public Comment getCommentAnswered() {
        return commentAnswered;
    }

    private void setCommentAnswered(Comment commentAnswered) {
        this.commentAnswered = commentAnswered;
    }

}
