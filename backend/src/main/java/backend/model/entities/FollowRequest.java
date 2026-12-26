package backend.model.entities;

import javax.persistence.*;

@Entity
public class FollowRequest {

    private Long id;
    private User user;
    private User userToFollow;

    protected FollowRequest() {
    }

    public static FollowRequest createNew(User user, User userToFollow) {
        return new FollowRequest(user, userToFollow);
    }

    private FollowRequest(User user, User userToFollow) {
        this.user = user;
        this.userToFollow = userToFollow;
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
    @JoinColumn(name = "userToFollowId")
    public User getUserToFollow() {
        return userToFollow;
    }

    private void setUserToFollow(User userToFollow) {
        this.userToFollow = userToFollow;
    }
}
