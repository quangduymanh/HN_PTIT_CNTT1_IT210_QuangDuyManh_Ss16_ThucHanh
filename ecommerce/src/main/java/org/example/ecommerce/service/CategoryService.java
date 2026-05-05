package org.example.ecommerce.service;


import lombok.RequiredArgsConstructor;
import org.example.ecommerce.model.Category;
import org.example.ecommerce.repository.CategoryRepository;
import org.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public List<Category> findAll() { return categoryRepository.findAll(); }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public Category save(Category category) { return categoryRepository.save(category); }

    public boolean deleteIfNoProducts(Long id) {
        long count = productRepository.countByCategoryId(id);
        if (count > 0) return false;
        categoryRepository.deleteById(id);
        return true;
    }
}
