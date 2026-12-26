package backend.rest.dtos;

import java.time.LocalDate;

public class UserPenaltyDto {

    private final Long id;
    private final LocalDate silencedUntil;
    private final LocalDate blockedUntil;

    public UserPenaltyDto(Long id, LocalDate silencedUntil, LocalDate blockedUntil) {
        this.id = id;
        this.silencedUntil = silencedUntil;
        this.blockedUntil = blockedUntil;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getSilencedUntil() {
        return silencedUntil;
    }

    public LocalDate getBlockedUntil() {
        return blockedUntil;
    }

}
