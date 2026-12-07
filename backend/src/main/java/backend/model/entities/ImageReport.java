package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ImageReport {

    private Long id;
    private UserReport.Reason reason;
    private String explanation;
    private Boolean resolved;
    private LocalDateTime date;
    private User user;
    private Image imageReported;

    protected ImageReport() {
    }

    public static ImageReport createNew(UserReport.Reason reason, String explanation, User user, Image imageReported) {
        return new ImageReport(reason, explanation, user, imageReported);
    }

    private ImageReport(UserReport.Reason reason, String explanation, User user, Image imageReported) {
        this.reason = reason;
        this.explanation = explanation;
        this.user = user;
        this.imageReported = imageReported;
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

    public UserReport.Reason getReason() {
        return reason;
    }

    private void setReason(UserReport.Reason reason) {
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
    @JoinColumn(name = "imageReportedId")
    public Image getImageReported() {
        return imageReported;
    }

    private void setImageReported(Image imageReported) {
        this.imageReported = imageReported;
    }
}
