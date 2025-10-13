package kz.keremet.market.service;

import kz.keremet.market.dto.catalog.ProductDto;
import kz.keremet.market.helper.PageDto;
import kz.keremet.market.model.catalog.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    PageDto<ProductDto> findAllWithPage(Pageable pageable, String searchText);

    Product findById(Long id);

    Product save(ProductDto productDto);

    void deleteById(Long id);

    List<ProductDto> findAll();
}
