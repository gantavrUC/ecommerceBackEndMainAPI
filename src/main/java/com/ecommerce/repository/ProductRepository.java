package com.ecommerce.repository;

import com.ecommerce.entity.Product;
import com.ecommerce.enums.ProductStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByIdAndDeletedFalse(Long id);

    List<Product> findAllByDeletedFalseAndStatus(ProductStatus status);

    // -----------------------------
    // Pagination & filtering methods
    // -----------------------------

    Page<Product> findAllByDeletedFalse(Pageable pageable);

    Page<Product> findAllByCategoryIdAndDeletedFalse(
            Long categoryId,
            Pageable pageable
    );
}


/*
*SELECT * FROM products
*WHERE category_id = ?
*AND deleted = false
*LIMIT ? OFFSET ?;
*/



/*
 * Why List and not Page?
 *
*Likely used internally (admin, dropdowns, background jobs)
*NOT meant for public product listing
*If this is used in public APIs → bad, switch to Page.
*/