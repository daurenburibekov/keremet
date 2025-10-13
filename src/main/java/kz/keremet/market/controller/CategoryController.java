package kz.keremet.market.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import kz.keremet.market.dto.catalog.CategoryDto;
import kz.keremet.market.helper.PageDto;
import kz.keremet.market.mapper.CategoryMapper;
import kz.keremet.market.model.catalog.Category;
import kz.keremet.market.service.CategoryService;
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
@RequestMapping("/category")
@Tag(name = "Категория", description = "Методы для работы с Категориями")
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    @Operation(summary = "Метод возвращающий список Категории с пагинацией")
    public ResponseEntity<PageDto<CategoryDto>> findAllForFilter(@PageableDefault(size = 15, sort = {Category.Fields.sort}, direction = Sort.Direction.DESC) Pageable pageable,
                                                                 @RequestParam(value = "searchText", required = false) String searchText) {
        return new ResponseEntity<>(categoryService.findAllWithPage(pageable, searchText), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Метод возвращающий Категорию по ID")
    public ResponseEntity<CategoryDto> findById(@PathVariable(value = "id") Long id) {
        return new ResponseEntity<>(categoryMapper.toDto(categoryService.findById(id)), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Метод для создания/редактирования Категории")
    public ResponseEntity<CategoryDto> save(@RequestBody CategoryDto categoryDto) {
        return new ResponseEntity<>(categoryMapper.toDto(categoryService.save(categoryDto)), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Метод для удаления Категории")
    public ResponseEntity<Void> delete(@PathVariable(value = "id") Long id) {
        categoryService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/all")
    @Operation(summary = "Метод возвращающий список всех Категории")
    public List<CategoryDto> findAll() {
        return categoryService.findAll();
    }
}
