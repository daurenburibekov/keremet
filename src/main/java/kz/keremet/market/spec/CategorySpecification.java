package kz.keremet.market.spec;

import kz.keremet.market.model.catalog.Category;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

public class CategorySpecification {

    public static Specification<Category> hasSearchText(String searchText) {
        return (root, query, criteriaBuilder) -> {
            if (searchText == null || searchText.isEmpty()) {
                return criteriaBuilder.conjunction(); // возвращает пустой критерий
            }
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), StringUtils.lowerCase(searchText) + "%");
        };
    }
}