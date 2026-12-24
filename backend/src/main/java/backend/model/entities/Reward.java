package backend.model.entities;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Reward {

    public enum FilterType {CREATION_DATE_DESC, CREATION_DATE_ASC, POINTS_COST_DESC, POINTS_COST_ASC, STOCK_DESC,
        STOCK_ASC, STOCK_ASC_ONLY_IN_STOCK};

    private Long id;
    private String name;
    private String description;
    private LocalDateTime creationDate;
    private LocalDate endDate;
    private Long pointsCost;
    private Long publicationsNeeded;
    private Long stock;
    private byte[] imgFile;
    private Boolean hidden;
    private User brand;

    protected Reward() {
    }

    public static Reward createNew(String name, String description, LocalDate endDate, Long pointsCost, Long publicationsNeeded,
        Long stock, byte[] imgFile, User brand) {
        return new Reward(name, description, endDate, pointsCost, publicationsNeeded, stock, imgFile, brand);
    }

    private Reward(String name, String description, LocalDate endDate, Long pointsCost, Long publicationsNeeded,
                   Long stock, byte[] imgFile, User brand) {
        this.name = name;
        this.description = description;
        this.endDate = endDate;
        this.pointsCost = pointsCost;
        this.publicationsNeeded = publicationsNeeded;
        this.stock = stock;
        this.imgFile = imgFile;
        this.brand = brand;
        this.creationDate = LocalDateTime.now();
        this.hidden = false;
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

    public String getDescription() {
        return description;
    }

    private void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    private void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    private void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Long getPointsCost() {
        return pointsCost;
    }

    private void setPointsCost(Long pointsCost) {
        this.pointsCost = pointsCost;
    }

    public Long getPublicationsNeeded() {
        return publicationsNeeded;
    }

    private void setPublicationsNeeded(Long publicationsNeeded) {
        this.publicationsNeeded = publicationsNeeded;
    }

    public Long getStock() {
        return stock;
    }

    private void setStock(Long stock) {
        this.stock = stock;
    }

    public void reduceStock() {
        this.stock -= 1;
    }

    public byte[] getImgFile() {
        return imgFile;
    }

    private void setImgFile(byte[] imgFile) {
        this.imgFile = imgFile;
    }

    public Boolean getHidden() {
        return hidden;
    }

    private void setHidden(Boolean hidden) {
        this.hidden = hidden;
    }

    public void hide() {
        this.hidden = true;
    }

    public void show() {
        this.hidden = false;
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
