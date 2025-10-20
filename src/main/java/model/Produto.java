package model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "TDS_SEC_MVC_TB_MERCADO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String categoria;

    private String descricao;

    private Double preco;

    private Integer estoque;
}