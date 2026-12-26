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

    private static String getQueryString(Long brandId, Boolean sameBrand, FilterRewardsType filterType) {

        String queryString = getInitialQueryString(brandId, sameBrand);

        if (filterType.getFilter() != null) {
            queryString += queryString.contains(" WHERE") ? " AND" : " WHERE";
            queryString += " " + filterType.getFilter();
        }

        queryString += " ORDER BY " + filterType.getOrderBy();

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
