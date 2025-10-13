package kz.keremet.market.service;

import kz.keremet.market.dto.catalog.CategoryDto;
import kz.keremet.market.helper.PageDto;
import kz.keremet.market.model.catalog.Category;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
    PageDto<CategoryDto> findAllWithPage(Pageable pageable, String searchText);

    Category findById(Long id);

    Category save(CategoryDto categoryDto);

    void deleteById(Long id);

    List<CategoryDto> findAll();
}
