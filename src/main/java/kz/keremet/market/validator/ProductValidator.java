package kz.keremet.market.validator;

import kz.keremet.market.model.catalog.Product;
import kz.keremet.market.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Objects;

import static kz.keremet.market.constants.ErrorConstants.NAME_EMPTY;
import static kz.keremet.market.constants.ErrorConstants.NAME_EXIST;

@Component
@RequiredArgsConstructor
public class ProductValidator implements Validator<Product> {
    private final ProductRepository productRepository;
    private final MessageSource messageSource;

    @Override
    public void validate(Product product) {
        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException(messageSource.getMessage(NAME_EMPTY, new String[]{"Продукт"}, LocaleContextHolder.getLocale()));
        }
        if (productRepository.existsByName(product.getName())) {
            throw new IllegalArgumentException(messageSource.getMessage(NAME_EXIST, new String[]{"Продукт"}, LocaleContextHolder.getLocale()));
        }
        if (Objects.isNull(product.getId()) || product.getId() == 0) {
            validateForCreate(product);
        } else {
            validateForUpdate(product);
        }
    }

    private void validateForCreate(Product product) {
    }

    private void validateForUpdate(Product product) {
    }
}
