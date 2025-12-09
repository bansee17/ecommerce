package com.example.demo.rest.model;

import java.net.URI;
import java.util.Objects;
import com.example.demo.rest.model.RestCreateOrderItem;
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
 * RestCreateOrderRequest
 */

@JsonTypeName("CreateOrderRequest")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-09T16:29:25.037338600+05:30[Asia/Calcutta]")
public class RestCreateOrderRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  @Valid
  private List<@Valid RestCreateOrderItem> items = new ArrayList<>();

  public RestCreateOrderRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public RestCreateOrderRequest(List<@Valid RestCreateOrderItem> items) {
    this.items = items;
  }

  public RestCreateOrderRequest items(List<@Valid RestCreateOrderItem> items) {
    this.items = items;
    return this;
  }

  public RestCreateOrderRequest addItemsItem(RestCreateOrderItem itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

  /**
   * Get items
   * @return items
  */
  @NotNull @Valid @Size(max = 1) 
  @Schema(name = "items", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("items")
  public List<@Valid RestCreateOrderItem> getItems() {
    return items;
  }

  public void setItems(List<@Valid RestCreateOrderItem> items) {
    this.items = items;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RestCreateOrderRequest createOrderRequest = (RestCreateOrderRequest) o;
    return Objects.equals(this.items, createOrderRequest.items);
  }

  @Override
  public int hashCode() {
    return Objects.hash(items);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RestCreateOrderRequest {\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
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

