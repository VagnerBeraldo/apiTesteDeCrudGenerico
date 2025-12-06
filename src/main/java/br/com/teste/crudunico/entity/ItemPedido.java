package br.com.teste.crudunico.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemPedido {
    private Long produtoId;
    private String nomeProduto;
    private Double precoUnitario;
    private Integer quantidade;

    public Double getSubtotal() {
        return precoUnitario * quantidade;
    }
}