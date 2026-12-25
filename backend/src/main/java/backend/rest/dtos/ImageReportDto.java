package backend.rest.dtos;

import java.time.LocalDateTime;

public class ImageReportDto {

    private final Long id;
    private final String reason;
    private final String explanation;
    private final Boolean resolved;
    private final LocalDateTime date;
    private final Long userId;
    private final Long imageReportedId;

    public ImageReportDto(Long id, String reason, String explanation, Boolean resolved, LocalDateTime date, Long userId, Long imageReportedId) {
        this.id = id;
        this.reason = reason;
        this.explanation = explanation;
        this.resolved = resolved;
        this.date = date;
        this.userId = userId;
        this.imageReportedId = imageReportedId;
    }

    public Long getId() {
        return id;
    }

    public String getReason() {
        return reason;
    }

    public String getExplanation() {
        return explanation;
    }

    public Boolean getResolved() {
        return resolved;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getImageReportedId() {
        return imageReportedId;
    }

}
