package backend.rest.dtos;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class RewardDto {

    private final Long id;
    private final String name;
    private final String description;
    private final LocalDateTime creationDate;
    private final LocalDate endDate;
    private final Long pointsCost;
    private final Long publicationsNeeded;
    private final Long stock;
    private final byte[] imgFile;
    private final Boolean hidden;
    private final Long brandId;

    public RewardDto(Long id, String name, String description, LocalDateTime creationDate, LocalDate endDate, Long pointsCost,
                     Long publicationsNeeded, Long stock, byte[] imgFile, Boolean hidden, Long brandId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.creationDate = creationDate;
        this.endDate = endDate;
        this.pointsCost = pointsCost;
        this.publicationsNeeded = publicationsNeeded;
        this.stock = stock;
        this.imgFile = imgFile;
        this.hidden = hidden;
        this.brandId = brandId;
    }

    public Long getId() {
        return id;
    }

    @NotNull
    @Size(min = 1, max = 60)
    public String getName() {
        return name;
    }

    @NotNull
    @Size(min = 1, max = 120)
    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    @NotNull
    public LocalDate getEndDate() {
        return endDate;
    }

    @NotNull
    public Long getPointsCost() {
        return pointsCost;
    }

    public Long getPublicationsNeeded() {
        return publicationsNeeded;
    }

    @NotNull
    public Long getStock() {
        return stock;
    }

    @NotNull
    public byte[] getImgFile() {
        return imgFile;
    }

    public Boolean getHidden() {
        return hidden;
    }

    @NotNull
    public Long getBrandId() {
        return brandId;
    }

}
