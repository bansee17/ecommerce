package com.example.demo.rest.model;

import java.net.URI;
import java.util.Objects;
import com.example.demo.rest.model.RestCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.io.Serializable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * RestUpdateItemRequest
 */

@JsonTypeName("UpdateItemRequest")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-09T16:29:25.037338600+05:30[Asia/Calcutta]")
public class RestUpdateItemRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  private String name;

  private String description;

  private Double price;

  private Integer stock;

  @Valid
  private List<@Valid RestCategory> categories = new ArrayList<>();

  public RestUpdateItemRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public RestUpdateItemRequest(List<@Valid RestCategory> categories) {
    this.categories = categories;
  }

  public RestUpdateItemRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
  */
  
  @Schema(name = "name", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public RestUpdateItemRequest description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
  */
  
  @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public RestUpdateItemRequest price(Double price) {
    this.price = price;
    return this;
  }

  /**
   * Get price
   * @return price
  */
  
  @Schema(name = "price", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("price")
  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }

  public RestUpdateItemRequest stock(Integer stock) {
    this.stock = stock;
    return this;
  }

  /**
   * Get stock
   * @return stock
  */
  
  @Schema(name = "stock", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("stock")
  public Integer getStock() {
    return stock;
  }

  public void setStock(Integer stock) {
    this.stock = stock;
  }

  public RestUpdateItemRequest categories(List<@Valid RestCategory> categories) {
    this.categories = categories;
    return this;
  }

  public RestUpdateItemRequest addCategoriesItem(RestCategory categoriesItem) {
    if (this.categories == null) {
      this.categories = new ArrayList<>();
    }
    this.categories.add(categoriesItem);
    return this;
  }

  /**
   * Get categories
   * @return categories
  */
  @NotNull @Valid @Size(min = 1) 
  @Schema(name = "categories", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("categories")
  public List<@Valid RestCategory> getCategories() {
    return categories;
  }

  public void setCategories(List<@Valid RestCategory> categories) {
    this.categories = categories;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RestUpdateItemRequest updateItemRequest = (RestUpdateItemRequest) o;
    return Objects.equals(this.name, updateItemRequest.name) &&
        Objects.equals(this.description, updateItemRequest.description) &&
        Objects.equals(this.price, updateItemRequest.price) &&
        Objects.equals(this.stock, updateItemRequest.stock) &&
        Objects.equals(this.categories, updateItemRequest.categories);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description, price, stock, categories);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RestUpdateItemRequest {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    price: ").append(toIndentedString(price)).append("\n");
    sb.append("    stock: ").append(toIndentedString(stock)).append("\n");
    sb.append("    categories: ").append(toIndentedString(categories)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

