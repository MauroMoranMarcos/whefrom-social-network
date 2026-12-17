package backend.model.entities;

import java.util.List;

public class ImageWithLikes {

    private final Image image;
    private final Long numImageLikes;

    public ImageWithLikes(Image image, Long numImageLikes) {
        this.image = image;
        this.numImageLikes = numImageLikes;
    }

    public Image getImage() {
        return image;
    }

    public Long getNumImageLikes() {
        return numImageLikes;
    }

    public static List<Image> toList(List<ImageWithLikes> imagesWithLikes) {
        return imagesWithLikes.stream()
                .map(ImageWithLikes::getImage)
                .toList();
    }

}
