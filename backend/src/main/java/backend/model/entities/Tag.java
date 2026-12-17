package backend.model.entities;

import javax.persistence.*;

@Entity
public class Tag {

    private Long id;
    private String name;
    private String link;
    private int coordinateX;
    private int coordinateY;
    private Category category;
    private Image image;
    private User brand;

    protected Tag() {
    }

    public static Tag createNew(String name, String link, int coordinateX, int coordinateY, Category category, Image image, User brand) {
        return new Tag(name, link,  coordinateX, coordinateY, category, image, brand);
    }

    private Tag(String name, String link, int coordinateX, int coordinateY, Category category, Image image, User brand) {
        this.name = name;
        this.link = link;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.category = category;
        this.image = image;
        this.brand = brand;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long getId() {
        return id;
    }

    private void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public String getLink() {
        return link;
    }

    private void setLink(String link) {
        this.link = link;
    }

    public int getCoordinateX() {
        return coordinateX;
    }

    private void setCoordinateX(int coordinateX) {
        this.coordinateX = coordinateX;
    }

    public int getCoordinateY() {
        return coordinateY;
    }

    private void setCoordinateY(int coordinateY) {
        this.coordinateY = coordinateY;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "categoryId")
    public Category getCategory() {
        return category;
    }

    private void setCategory(Category category) {
        this.category = category;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "imageId")
    public Image getImage() {
        return image;
    }

    private void setImage(Image image) {
        this.image = image;
    }

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "brandId")
    public User getBrand() {
        return brand;
    }

    private void setBrand(User brand) {
        this.brand = brand;
    }

    public void updateTag(String name, String link, Category category, User brand) {
        this.name = name;
        this.link = link;
        this.category = category;
        this.brand = brand;
    }

}
