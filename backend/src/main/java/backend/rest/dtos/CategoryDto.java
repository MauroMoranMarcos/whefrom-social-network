package backend.rest.dtos;

public class CategoryDto {

    private final Long id;
    private final String name;
    private final Boolean active;

    public CategoryDto(Long id, String name, Boolean active) {
        this.id = id;
        this.name = name;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Boolean getActive() {
        return active;
    }

}
