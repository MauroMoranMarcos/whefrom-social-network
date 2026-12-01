package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Image {

    private Long id;
    private String title;
    private String description;
    private String location;
    private byte[] imgFile;
    private LocalDateTime date;
    private Boolean hidden;
    private User user;

    protected Image() {
    }

    public static Image createNew(String title, String description, String location, byte[] imgFile, User user) {
        return new Image(title, description, location, imgFile, user);
    }

    private Image(String title, String description, String location, byte[] imgFile, User user) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.imgFile = imgFile;
        this.user = user;
        this.date = LocalDateTime.now();
        this.hidden = false;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    private void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    private void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    private void setLocation(String location) {
        this.location = location;
    }

    public void updateImage(String title, String description, String location) {
        this.title = title;
        this.description = description;
        this.location = location;
    }

    public byte[] getImgFile() {
        return imgFile;
    }

    private void setImgFile(byte[] imgFile) {
        this.imgFile = imgFile;
    }

    public LocalDateTime getDate() {
        return date;
    }

    private void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Boolean getHidden() {
        return hidden;
    }

    private void setHidden(Boolean hidden) {
        this.hidden = hidden;
    }

    public void hide() {
        this.hidden = true;
    }

    public void show() {
        this.hidden = false;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")
    public User getUser() {
        return user;
    }

    private void setUser(User user) {
        this.user = user;
    }
}
