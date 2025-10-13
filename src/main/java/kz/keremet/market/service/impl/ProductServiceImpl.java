package kz.keremet.market.service.impl;

import kz.keremet.market.dto.catalog.ProductDto;
import kz.keremet.market.exception.CustomException;
import kz.keremet.market.helper.PageDto;
import kz.keremet.market.mapper.ProductMapper;
import kz.keremet.market.model.catalog.Product;
import kz.keremet.market.repo.ProductRepository;
import kz.keremet.market.service.ProductService;
import kz.keremet.market.spec.ProductSpecification;
import kz.keremet.market.validator.ProductValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

import static kz.keremet.market.constants.ErrorConstants.NOT_FOUND;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final ProductValidator productValidator;

    private final MessageSource messageSource;

    @Override
    public PageDto<ProductDto> findAllWithPage(Pageable pageable, String searchText) {
        Specification<Product> spec = ProductSpecification.hasSearchText(searchText);
        Page<Product> all = productRepository.findAll(spec, pageable);

        List<ProductDto> categoryDtos = all.getContent().stream()
                .map(productMapper::toDto)
                .toList();

        return PageDto.<ProductDto>builder().pageCount(all.getTotalPages())
                .recordCount(all.getTotalElements())
                .records(categoryDtos)
                .pageSize(pageable.getPageSize())
                .pageNumber(pageable.getPageNumber())
                .build();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() ->
                new CustomException(messageSource.getMessage(NOT_FOUND, new String[]{"Продукт", String.valueOf(id)}, LocaleContextHolder.getLocale()), HttpStatus.BAD_REQUEST));
    }

    @Override
    @Transactional
    public Product save(ProductDto productDto) {
        Product category = productMapper.toDomain(productDto);
        productValidator.validate(category);
        return productRepository.save(category);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Product byCode = findById(id);
        productRepository.delete(byCode);
    }

    @Override
    public List<ProductDto> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }
}
