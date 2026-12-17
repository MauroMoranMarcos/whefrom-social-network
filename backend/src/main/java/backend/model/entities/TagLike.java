package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TagLike {

    private Long id;
    private LocalDateTime date;
    private User user;
    private Tag tag;

    protected TagLike() {
    }

    public static TagLike createNew(User user, Tag tag) {
        return new TagLike(user, tag);
    }

    private TagLike(User user, Tag tag) {
        this.user = user;
        this.tag = tag;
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
    @JoinColumn(name = "tagId")
    public Tag getTag() {
        return tag;
    }

    private void setTag(Tag tag) {
        this.tag = tag;
    }
    
}
