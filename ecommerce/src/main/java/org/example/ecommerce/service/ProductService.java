package org.example.ecommerce.service;


import lombok.RequiredArgsConstructor;
import org.example.ecommerce.dto.ProductSearchCriteria;
import org.example.ecommerce.model.Product;
import org.example.ecommerce.repository.ProductRepository;
import org.example.ecommerce.specification.ProductSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final String UPLOAD_DIR = "uploads/";

    public Page<Product> searchProducts(ProductSearchCriteria criteria, Pageable pageable) {
        return productRepository.findAll(ProductSpecification.filterBy(criteria), pageable);
    }

    public Page<Product> findAll(Pageable pageable) { return productRepository.findAll(pageable); }
    public List<Product> findAll() { return productRepository.findAll(); }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product save(Product product, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            Path dir = Paths.get(UPLOAD_DIR);
            if (!Files.exists(dir)) Files.createDirectories(dir);

            String original = imageFile.getOriginalFilename();
            String ext = (original != null && original.contains("."))
                    ? original.substring(original.lastIndexOf(".")) : ".jpg";
            String fileName = UUID.randomUUID() + ext;
            Files.copy(imageFile.getInputStream(), dir.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING);
            product.setImage(fileName);
        }
        return productRepository.save(product);
    }

    public void deleteById(Long id) { productRepository.deleteById(id); }
}
