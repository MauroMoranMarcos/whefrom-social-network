package backend.model.entities;

import javax.persistence.*;

@Entity
public class RewardClaimed {

    private Long id;
    private User user;
    private Reward reward;

    protected RewardClaimed() {
    }

    public static RewardClaimed createNew(User user, Reward reward) {
        return new RewardClaimed(user, reward);
    }

    private RewardClaimed(User user, Reward reward) {
        this.user = user;
        this.reward = reward;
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
    @JoinColumn(name = "rewardId")
    public Reward getReward() {
        return reward;
    }

    private void setReward(Reward reward) {
        this.reward = reward;
    }

}
