package backend.model.services.rewardLogic;

public enum FilterRewardsType {

    CREATION_DATE_DESC("r.creationDate DESC"),
    CREATION_DATE_ASC("r.creationDate ASC"),
    POINTS_COST_DESC("r.pointsCost DESC"),
    POINTS_COST_ASC("r.pointsCost ASC"),
    STOCK_DESC("r.stock DESC"),
    STOCK_ASC("r.stock ASC"),
    STOCK_ASC_ONLY_IN_STOCK("r.stock ASC", "r.stock > 0");

    private final String orderBy;
    private final String filter;

    FilterRewardsType(String orderBy) {
        this(orderBy, null);
    }

    FilterRewardsType(String orderBy, String filter) {
        this.orderBy = orderBy;
        this.filter = filter;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public String getFilter() {
        return filter;
    }

}
