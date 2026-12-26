package backend.model.daos;

import backend.model.entities.Reward;
import backend.model.services.rewardLogic.FilterRewardsType;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

public class CustomizedRewardDaoImpl implements CustomizedRewardDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Slice<Reward> find(Long brandId, Boolean sameBrand, FilterRewardsType filterType, int page, int size) {

        String queryString = getQueryString(brandId, sameBrand, filterType);

        Query query = entityManager.createQuery(queryString).setFirstResult(page * size).setMaxResults(size + 1);

        if (brandId != 0) {
            query.setParameter("brandId", brandId);
        }

        List<Reward> rewards = query.getResultList();

        boolean hasNext = rewards.size() == size + 1;

        if (hasNext) {
            rewards.remove(rewards.size() - 1);
        }

        return new SliceImpl<>(rewards, PageRequest.of(page, size), hasNext);

    }

    private static String addFilters(FilterRewardsType filterType) {

        if (filterType == FilterRewardsType.STOCK_ASC_ONLY_IN_STOCK) {
            return " r.stock > 0";
        }

        return "";
    }

    private static String addOrderBy(FilterRewardsType filterType) {

        switch (filterType) {
            case CREATION_DATE_DESC -> {
                return " ORDER BY r.creationDate DESC";
            }
            case CREATION_DATE_ASC -> {
                return " ORDER BY r.creationDate ASC";
            }
            case POINTS_COST_DESC -> {
                return " ORDER BY r.pointsCost DESC";
            }
            case POINTS_COST_ASC -> {
                return " ORDER BY r.pointsCost ASC";
            }
            case STOCK_DESC -> {
                return " ORDER BY r.stock DESC";
            }
            case STOCK_ASC, STOCK_ASC_ONLY_IN_STOCK -> {
                return " ORDER BY r.stock ASC";
            }
        }

        return "";
    }

    private static String getQueryString(Long brandId, Boolean sameBrand, FilterRewardsType filterType) {

        String queryString = getInitialQueryString(brandId, sameBrand);

        String additionalFilter = addFilters(filterType);

        if (!additionalFilter.isEmpty()) {
            queryString += queryString.contains(" WHERE") ? " AND" : " WHERE";
            queryString += additionalFilter;
        }

        queryString += addOrderBy(filterType);

        return queryString;
    }

    private static String getInitialQueryString(Long brandId, Boolean sameBrand) {

        String queryString = "SELECT r FROM Reward r";

        if (brandId != 0) {
            queryString += " WHERE r.brand.id = :brandId";
        }

        if (!sameBrand) {
            queryString += brandId != 0 ? " AND" : " WHERE";
            queryString += " r.hidden = false";
        }

        return queryString;

    }

}
