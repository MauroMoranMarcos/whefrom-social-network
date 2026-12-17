package backend.model.entities;

import javax.persistence.*;

@Entity
public class ImageSeenInFeed {

    private Long id;
    private User user;
    private Image image;

    protected ImageSeenInFeed() {
    }

    public static ImageSeenInFeed createNew(User user, Image image) {
        return new ImageSeenInFeed(user, image);
    }

    private ImageSeenInFeed(User user, Image image) {
        this.user = user;
        this.image = image;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    private void setId(Long id) {
        this.id = id;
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
}
