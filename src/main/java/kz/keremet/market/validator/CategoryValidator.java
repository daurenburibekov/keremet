package kz.keremet.market.validator;

import kz.keremet.market.model.catalog.Category;
import kz.keremet.market.repo.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Objects;

import static kz.keremet.market.constants.ErrorConstants.*;

@Component
@RequiredArgsConstructor
public class CategoryValidator implements Validator<Category> {
    private final CategoryRepository categoryRepository;
    private final MessageSource messageSource;

    @Override
    public void validate(Category category) {
        if (category.getName() == null || category.getName().isBlank()) {
            throw new IllegalArgumentException(messageSource.getMessage(NAME_EMPTY, new String[]{"Категория"}, LocaleContextHolder.getLocale()));
        }
        if (categoryRepository.existsByName(category.getName())) {
            throw new IllegalArgumentException(messageSource.getMessage(NAME_EXIST, new String[]{"Категория"}, LocaleContextHolder.getLocale()));
        }
        if (Objects.isNull(category.getId()) || category.getId() == 0) {
            validateForCreate(category);
        } else {
            validateForUpdate(category);
        }
    }

    private void validateForCreate(Category category) {
    }

    private void validateForUpdate(Category category) {
    }
}
