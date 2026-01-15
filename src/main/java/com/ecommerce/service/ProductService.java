package com.ecommerce.service;

import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Page<Product> getProducts(
            Long categoryId,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        if (categoryId != null) {
            return productRepository
                    .findAllByCategoryIdAndDeletedFalse(
                            categoryId,
                            pageable
                    );
        }

        return productRepository.findAllByDeletedFalse(pageable);
    }
}




//
//It builds a Pageable object from client inputs (page, size, sortBy, direction) so pagination and sorting happen at the database level, not in memory.