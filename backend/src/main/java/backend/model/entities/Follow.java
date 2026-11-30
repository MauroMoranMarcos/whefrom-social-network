package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Follow {

    private Long id;
    private LocalDateTime since;
    private User user;
    private User followsUser;

    protected Follow() {
    }

    public static Follow createNew(User user, User followsUser) {
        return new Follow(user, followsUser);
    }

    private Follow(User user, User followsUser) {
        this.since = LocalDateTime.now();
        this.user = user;
        this.followsUser = followsUser;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    private void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getSince() {
        return since;
    }

    private void setSince(LocalDateTime since) {
        this.since = since;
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
    @JoinColumn(name = "followsUserId")
    public User getFollowsUser() {
        return followsUser;
    }

    private void setFollowsUser(User followsUser) {
        this.followsUser = followsUser;
    }
}
