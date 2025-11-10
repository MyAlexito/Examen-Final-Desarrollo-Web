package com.umg.edu.gt.dev.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.umg.edu.gt.dev.model.Producto;
import java.util.ArrayList;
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
 * PedidoInput
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-10-18T12:19:30.259373500-06:00[America/Guatemala]")
public class PedidoInput implements Serializable {

  private static final long serialVersionUID = 1L;

  @JsonProperty("clienteId")
  private Integer clienteId;

  @JsonProperty("productos")
  @Valid
  private List<Producto> productos = new ArrayList<>();

  public PedidoInput clienteId(Integer clienteId) {
    this.clienteId = clienteId;
    return this;
  }

  /**
   * Get clienteId
   * @return clienteId
  */
  @NotNull 
  @Schema(name = "clienteId", required = true)
  public Integer getClienteId() {
    return clienteId;
  }

  public void setClienteId(Integer clienteId) {
    this.clienteId = clienteId;
  }

  public PedidoInput productos(List<Producto> productos) {
    this.productos = productos;
    return this;
  }

  public PedidoInput addProductosItem(Producto productosItem) {
    this.productos.add(productosItem);
    return this;
  }

  /**
   * Get productos
   * @return productos
  */
  @NotNull @Valid 
  @Schema(name = "productos", required = true)
  public List<Producto> getProductos() {
    return productos;
  }

  public void setProductos(List<Producto> productos) {
    this.productos = productos;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PedidoInput pedidoInput = (PedidoInput) o;
    return Objects.equals(this.clienteId, pedidoInput.clienteId) &&
        Objects.equals(this.productos, pedidoInput.productos);
  }

  @Override
  public int hashCode() {
    return Objects.hash(clienteId, productos);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PedidoInput {\n");
    sb.append("    clienteId: ").append(toIndentedString(clienteId)).append("\n");
    sb.append("    productos: ").append(toIndentedString(productos)).append("\n");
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

