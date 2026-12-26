package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class UserReport {

    public enum Reason {IDENTITY_FRAUD, UNDER_16, SPAM, NAKED_OR_SEXUAL_ACTIVITY, VIOLENCE, BULLYING, FRAUD};

    private Long id;
    private Reason reason;
    private String explanation;
    private Boolean resolved;
    private LocalDateTime date;
    private User user;
    private User userReported;

    protected UserReport() {
    }

    public static UserReport createNew(Reason reason, String explanation, User user, User userReported) {
        return new UserReport(reason, explanation, user, userReported);
    }

    private UserReport(Reason reason, String explanation, User user, User userReported) {
        this.reason = reason;
        this.explanation = explanation;
        this.user = user;
        this.userReported = userReported;
        this.resolved = false;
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

    public Reason getReason() {
        return reason;
    }

    private void setReason(Reason reason) {
        this.reason = reason;
    }

    public String getExplanation() {
        return explanation;
    }

    private void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public Boolean getResolved() {
        return resolved;
    }

    private void setResolved(Boolean resolved) {
        this.resolved = resolved;
    }

    public void resolve() {
        this.resolved = true;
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
    @JoinColumn(name = "userReportedId")
    public User getUserReported() {
        return userReported;
    }

    private void setUserReported(User userReported) {
        this.userReported = userReported;
    }
}
