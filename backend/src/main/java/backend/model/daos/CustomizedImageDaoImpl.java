package backend.model.daos;

import backend.model.entities.Image;
import backend.model.entities.Tag;
import backend.model.entities.UserSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class CustomizedImageDaoImpl implements CustomizedImageDao {

    @Autowired
    private TagDao tagDao;

    @Autowired
    private UserSettingsDao userSettingsDao;

    @PersistenceContext
    private EntityManager entityManager;

    private String[] getTokens(String keywords) {

        if (keywords == null || keywords.length() == 0) {
            return new String[0];
        } else {
            return keywords.split("\\s");
        }

    }

    @Override
    public Slice<Image> find(Long categoryId, String text, int page, int size) {

        String[] tokens = getTokens(text);

        String queryString = "SELECT i FROM Image i WHERE i.hidden = false " +
                "AND EXISTS (" +
                "    SELECT us FROM UserSettings us " +
                "    WHERE us.user = i.user " +
                "    AND us.privacyPublic = true)";

        queryString = addCategoryFilter(categoryId, queryString);

        queryString = addKeywordsFilter(tokens, queryString);

        queryString += " ORDER BY i.title";

        Query query = entityManager.createQuery(queryString).setFirstResult(page * size).setMaxResults(size + 1);

        setQueryParameters(categoryId, query, tokens);

        List<Image> images = query.getResultList();

        boolean hasNext = images.size() == size + 1;

        if (hasNext) {
            images.remove(images.size() - 1);
        }

        return new SliceImpl<>(images, PageRequest.of(page, size), hasNext);

    }

    private static void setQueryParameters(Long categoryId, Query query, String[] tokens) {

        if (categoryId != null) {
            query.setParameter("categoryId", categoryId);
        }

        for (int i = 0; i < tokens.length; i++) {
            query.setParameter("token" + i, '%' + tokens[i] + '%');
        }

    }

    private static String addKeywordsFilter(String[] tokens, String queryString) {

        for (int i = 0; i < tokens.length; i++) {
            queryString += " AND LOWER(i.title) LIKE LOWER(:token" + i + ")";
        }

        return queryString;

    }

    private static String addCategoryFilter(Long categoryId, String queryString) {

        if (categoryId != null) {
            queryString += " AND EXISTS (" +
                    "SELECT t FROM Tag t " +
                    "WHERE t.image = i " +
                    "AND t.category.id = :categoryId)";
        }

        return queryString;

    }

    @Override
    public Slice<Image> findByUserId(Long userId, Boolean sameUser, int page, int size) {

        String queryString = getQueryString(sameUser);

        Query query = entityManager.createQuery(queryString).setFirstResult(page*size).setMaxResults(size+1);

        query.setParameter("userId", userId);

        List<Image> images = query.getResultList();

        boolean hasNext = images.size() == size + 1;

        if (hasNext) {
            images.remove(images.size() - 1);
        }

        return new SliceImpl<>(images, PageRequest.of(page, size), hasNext);

    }

    private static String getQueryString(Boolean sameUser) {

        String queryString;

        if (!sameUser) {
            queryString = "SELECT i FROM Image i WHERE i.user.id = :userId AND i.hidden = false";
        } else {
            queryString = "SELECT i FROM Image i WHERE i.user.id = :userId";
        }

        queryString += " ORDER BY i.title";

        return queryString;

    }
}
