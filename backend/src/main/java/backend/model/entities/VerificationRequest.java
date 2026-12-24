package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class VerificationRequest {

    private Long id;
    private LocalDateTime date;
    private User brand;

    protected VerificationRequest() {
    }

    public static VerificationRequest createNew(User brand) {
        return new VerificationRequest(brand);
    }

    private VerificationRequest(User brand) {
        this.brand = brand;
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
    @JoinColumn(name = "brandId")
    public User getBrand() {
        return brand;
    }

    private void setBrand(User brand) {
        this.brand = brand;
    }
}
