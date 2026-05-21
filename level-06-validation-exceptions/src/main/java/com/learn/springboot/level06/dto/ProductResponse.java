package com.learn.springboot.level06.dto;

import java.math.BigDecimal;

import com.learn.springboot.level06.Product;

/**
 * The RESPONSE DTO — the shape of data the API SENDS BACK.
 *
 * Keeping a separate response type means you choose exactly what to expose. You
 * could hide internal fields, rename things, or combine data from several
 * entities — all without changing your database model.
 */
public record ProductResponse(Long id, String name, BigDecimal price, int quantity) {

    /** A small factory to map an entity to its response DTO. */
    public static ProductResponse from(Product p) {
        return new ProductResponse(p.getId(), p.getName(), p.getPrice(), p.getQuantity());
    }
}
