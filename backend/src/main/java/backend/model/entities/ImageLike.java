package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ImageLike {

    private Long id;
    private LocalDateTime date;
    private User user;
    private Image image;

    protected ImageLike() {
    }

    public static ImageLike createNew(User user, Image image) {
        return new ImageLike(user, image);
    }

    private ImageLike(User user, Image image) {
        this.user = user;
        this.image = image;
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
}
