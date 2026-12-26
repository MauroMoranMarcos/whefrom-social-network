package backend.rest.dtos;

import java.util.List;

public class BlockDto<T> {

    private final List<T> items;
    private final boolean existMoreItems;

    public BlockDto(List<T> items, boolean existMoreItems) {

        this.items = items;
        this.existMoreItems = existMoreItems;

    }

    public List<T> getItems() {
        return items;
    }

    public boolean getExistMoreItems() {
        return existMoreItems;
    }

}
