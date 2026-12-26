package backend.model.daos;

import backend.model.entities.User;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

public class CustomizedUserDaoImpl implements CustomizedUserDao {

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
    public Slice<User> find(String text, Boolean onlyBrands, int page, int size) {

        String[] tokens = getTokens(text);

        String queryString = getInitialQueryString(onlyBrands);

        queryString += addQueryKeywords(tokens);

        queryString += addOrderBy(onlyBrands);

        Query query = entityManager.createQuery(queryString).setFirstResult(page * size).setMaxResults(size + 1);

        for (int i = 0; i < tokens.length; i++) {
            query.setParameter("token" + i, '%' + tokens[i] + '%');
        }

        List<User> users = query.getResultList();

        boolean hasNext = users.size() == size + 1;

        if (hasNext) {
            users.remove(users.size() - 1);
        }

        return new SliceImpl<>(users, PageRequest.of(page, size), hasNext);

    }

    private static String addQueryKeywords(String[] tokens) {

        String queryString = "";

        if (tokens.length > 0) {

            queryString += "AND (";

            for (int i = 0; i < tokens.length - 1; i++) {
                queryString += "LOWER(u.userName) LIKE LOWER(:token" + i + ") ";
                queryString += "OR LOWER(u.name) LIKE LOWER(:token" + i + ") AND ";
            }

            queryString += "LOWER(u.userName) LIKE LOWER(:token" + (tokens.length - 1) + ")";
            queryString += " OR LOWER(u.name) LIKE LOWER(:token" + (tokens.length - 1) + ")";
            queryString += ")";

        }

        return queryString;

    }

    private static String addOrderBy(Boolean onlyBrands) {

        if (onlyBrands) {
            return " ORDER BY u.verified DESC";
        } else {
            return " ORDER BY u.userName";
        }

    }

    private static String getInitialQueryString(Boolean onlyBrands) {

        return "SELECT u FROM User u WHERE u.role " + (onlyBrands ? "= 1" : "!= 2");

    }
}
