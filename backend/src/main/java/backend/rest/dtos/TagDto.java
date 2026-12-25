package backend.rest.dtos;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class TagDto {

    private final Long id;
    private final String name;
    private final String link;
    private final int coordinateX;
    private final int coordinateY;
    private final Long categoryId;
    private final Long imageId;
    private final Long brandId;

    public TagDto(Long id, String name, String link, int coordinateX, int coordinateY, Long categoryId, Long imageId, Long brandId) {
        this.id = id;
        this.name = name;
        this.link = link;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.categoryId = categoryId;
        this.imageId = imageId;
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
    @Size(min = 1, max = 600)
    public String getLink() {
        return link;
    }

    @NotNull
    public int getCoordinateX() {
        return coordinateX;
    }

    @NotNull
    public int getCoordinateY() {
        return coordinateY;
    }

    @NotNull
    public Long getCategoryId() {
        return categoryId;
    }

    @NotNull
    public Long getImageId() {
        return imageId;
    }

    public Long getBrandId() {
        return brandId;
    }

}
