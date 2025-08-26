package com.eshopping.productservice.entity;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productId;

    private String productType;
    private String productName;
    private String category;

    private double price;
    private String description;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String image; // Comma-separated URLs

    @Lob
    @Column(columnDefinition = "TEXT")
    private String rating; // JSON string of Map<Integer, Double>

    @Lob
    @Column(columnDefinition = "TEXT")
    private String review; // JSON string of Map<Integer, String>

    @Lob
    @Column(columnDefinition = "TEXT")
    private String specification; // JSON string of Map<String, String>

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<String> getImageAsList() throws IOException {
        if (image == null || image.isBlank()) return List.of();
        return objectMapper.readValue(image, new TypeReference<List<String>>() {});
    }

    public void setImageFromList(List<String> imageList) throws IOException {
        this.image = objectMapper.writeValueAsString(imageList);
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public Map<Integer, Double> getRatingAsMap() throws IOException {
        if (rating == null || rating.isBlank()) return Map.of();
        return objectMapper.readValue(rating, new TypeReference<Map<Integer, Double>>() {});
    }

    public void setRatingFromMap(Map<Integer, Double> ratingMap) throws IOException {
        this.rating = objectMapper.writeValueAsString(ratingMap);
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public Map<Integer, String> getReviewAsMap() throws IOException {
        if (review == null || review.isBlank()) return Map.of();
        return objectMapper.readValue(review, new TypeReference<Map<Integer, String>>() {});
    }

    public void setReviewFromMap(Map<Integer, String> reviewMap) throws IOException {
        this.review = objectMapper.writeValueAsString(reviewMap);
    }

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public Map<String, String> getSpecificationAsMap() throws IOException {
        if (specification == null || specification.isBlank()) return Map.of();
        return objectMapper.readValue(specification, new TypeReference<Map<String, String>>() {});
    }

    public void setSpecificationFromMap(Map<String, String> specificationMap) throws IOException {
        this.specification = objectMapper.writeValueAsString(specificationMap);
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productType='" + productType + '\'' +
                ", productName='" + productName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", image='" + image + '\'' +
                ", rating='" + rating + '\'' +
                ", review='" + review + '\'' +
                ", specification='" + specification + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return productId == product.productId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }
} 
