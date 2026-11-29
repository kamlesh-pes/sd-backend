package com.sahastra.backend.service;

import com.sahastra.backend.api.dto.SearchProductResponse;
import com.sahastra.backend.domain.document.ProductDocument;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SearchServiceTest {

    @Test
    void searchResponseIncludesIndexedImageUrls() {
        Map<String, Object> images = Map.of(
                "primary", "/media/products/product.jpg",
                "thumbnail", "/media/products/product-thumb.jpg");
        ProductDocument document = ProductDocument.builder()
                .images(images)
                .build();

        SearchProductResponse response = new SearchService(null).mapDocument(document, 1.0);

        assertEquals(images, response.getImages());
    }
}
