package kz.keremet.market.service.impl;

import kz.keremet.market.dto.catalog.CategoryDto;
import kz.keremet.market.exception.CustomException;
import kz.keremet.market.helper.PageDto;
import kz.keremet.market.mapper.CategoryMapper;
import kz.keremet.market.model.catalog.Category;
import kz.keremet.market.repo.CategoryRepository;
import kz.keremet.market.service.CategoryService;
import kz.keremet.market.spec.CategorySpecification;
import kz.keremet.market.validator.CategoryValidator;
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
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final CategoryValidator categoryValidator;

    private final MessageSource messageSource;

    @Override
    public PageDto<CategoryDto> findAllWithPage(Pageable pageable, String searchText) {
        Specification<Category> spec = CategorySpecification.hasSearchText(searchText);
        Page<Category> all = categoryRepository.findAll(spec, pageable);

        List<CategoryDto> categoryDtos = all.getContent().stream()
                .map(categoryMapper::toDto)
                .toList();

        return PageDto.<CategoryDto>builder().pageCount(all.getTotalPages())
                .recordCount(all.getTotalElements())
                .records(categoryDtos)
                .pageSize(pageable.getPageSize())
                .pageNumber(pageable.getPageNumber())
                .build();
    }

    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() ->
                new CustomException(messageSource.getMessage(NOT_FOUND, new String[]{"Категория"}, LocaleContextHolder.getLocale()), HttpStatus.BAD_REQUEST));
    }

    @Override
    @Transactional
    public Category save(CategoryDto categoryDto) {
        Category category = categoryMapper.toDomain(categoryDto);
        categoryValidator.validate(category);
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Category byCode = findById(id);
        categoryRepository.delete(byCode);
    }

    @Override
    public List<CategoryDto> findAll() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toDto)
                .collect(Collectors.toList());
    }
}
