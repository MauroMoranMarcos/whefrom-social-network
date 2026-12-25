package backend.rest.dtos;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

public class CommentDto {

    private final Long id;
    private final String text;
    private final LocalDateTime date;
    private final Long userId;
    private final Long imageId;
    private final Long numAnswers;
    private final Long commentAnsweredId;

    public CommentDto(Long id, String text, LocalDateTime date, Long userId, Long imageId, Long numAnswers,
                      Long commentAnsweredId) {
        this.id = id;
        this.text = text;
        this.date = date;
        this.userId = userId;
        this.imageId = imageId;
        this.numAnswers = numAnswers;
        this.commentAnsweredId = commentAnsweredId;
    }

    public Long getId() {
        return id;
    }

    @NotNull
    @Size(min = 1, max = 100)
    public String getText() {
        return text;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @NotNull
    public Long getUserId() {
        return userId;
    }

    @NotNull
    public Long getImageId() {
        return imageId;
    }

    @NotNull
    public Long getNumAnswers() {
        return numAnswers;
    }

    public Long getCommentAnsweredId() {
        return commentAnsweredId;
    }

}
