package backend.rest.dtos;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

public class ImageDto {

    public interface AllValidations {}

    private final Long id;
    private final String title;
    private final String description;
    private final String location;
    private final byte[] imgFile;
    private final LocalDateTime date;
    private final Boolean hidden;
    private final Long userId;

    public ImageDto(Long id, String title, String description, String location, byte[] imgFile, LocalDateTime date,
                    Boolean hidden, Long userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.imgFile = imgFile;
        this.date = date;
        this.hidden = hidden;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    @NotNull(groups={ImageDto.AllValidations.class})
    @Size(min=1, max=60, groups={ImageDto.AllValidations.class})
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    @NotNull(groups={UserDto.AllValidations.class})
    public byte[] getImgFile() {
        return imgFile;
    }

    @NotNull(groups={UserDto.AllValidations.class})
    public LocalDateTime getDate() {
        return date;
    }

    public Boolean getHidden() {
        return hidden;
    }

    @NotNull(groups={UserDto.AllValidations.class})
    public Long getUserId() {
        return userId;
    }

}
