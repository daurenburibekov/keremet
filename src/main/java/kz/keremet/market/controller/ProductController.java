package kz.keremet.market.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import kz.keremet.market.dto.catalog.CategoryDto;
import kz.keremet.market.dto.catalog.ProductDto;
import kz.keremet.market.helper.PageDto;
import kz.keremet.market.mapper.CategoryMapper;
import kz.keremet.market.mapper.ProductMapper;
import kz.keremet.market.model.catalog.Category;
import kz.keremet.market.model.catalog.Product;
import kz.keremet.market.service.CategoryService;
import kz.keremet.market.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
@Tag(name = "Продукт", description = "Методы для работы с Продуктами")
public class ProductController {
    private final ProductService productService;
    private final ProductMapper productMapper;

    @GetMapping
    @Operation(summary = "Метод возвращающий список Продуктов с пагинацией")
    public ResponseEntity<PageDto<ProductDto>> findAllForFilter(@PageableDefault(size = 15, sort = {Product.Fields.name}, direction = Sort.Direction.DESC) Pageable pageable,
                                                                @RequestParam(value = "searchText", required = false) String searchText) {
        return new ResponseEntity<>(productService.findAllWithPage(pageable, searchText), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Метод возвращающий Продукт по ID")
    public ResponseEntity<ProductDto> findById(@PathVariable(value = "id") Long id) {
        return new ResponseEntity<>(productMapper.toDto(productService.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Метод для создания/редактирования Продукта")
    public ResponseEntity<ProductDto> save(@RequestBody ProductDto productDto) {
        return new ResponseEntity<>(productMapper.toDto(productService.save(productDto)), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Метод для удаления Продукта")
    public ResponseEntity<Void> delete(@PathVariable(value = "id") Long id) {
        productService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/all")
    @Operation(summary = "Метод возвращающий список всех Продуктов")
    public List<ProductDto> findAll() {
        return productService.findAll();
    }
}
