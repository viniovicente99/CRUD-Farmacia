package com.farmacia.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O código do Produto é obrigatório!")
	@Column(unique = true)
	@Size(min = 5, max = 25, message = "O atributo sku deve conter no mínimo 5 caracteres e no máximo 25.")
	private String sku;

	@NotBlank(message = "O atributo Gtin é obrigatório!")
	@Column(unique = true)
	@Size(min = 5, max = 20, message = "O atributo gtin deve conter no mínimo 5 caracteres e no máximo 20.")
	private String gtin;

	@NotBlank(message = "O atributo descrição é obrigatório!")
	@Size(min = 3, max = 120, message = "O atributo descrição deve ter no minimo 3 e no máximo 120 caracteres.")
	private String description;

	@Min(1)
	@Max(999999)
	private int stock;

	@NotNull
	@DecimalMin("0.01")
	@DecimalMax("9999999.99")
	private BigDecimal price;

	@ManyToOne
	@JsonIgnoreProperties("produto")
	private Categoria categoria;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getGtin() {
		return gtin;
	}

	public void setGtin(String gtin) {
		this.gtin = gtin;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

}
