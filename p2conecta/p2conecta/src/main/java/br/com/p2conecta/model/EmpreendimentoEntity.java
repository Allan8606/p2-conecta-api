package br.com.p2conecta.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_empreendimento")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmpreendimentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empreendimento")
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(length = 200)
    private String endereco;

    @Column(length = 120, nullable = false)
    private String contato;

    @ManyToOne
    @JoinColumn(name = "id_empreendedor", nullable = false)
    private EmpreendedorEntity empreendedor;

    @ElementCollection
    @CollectionTable(
            name = "tb_empreendimento_imagens",
            joinColumns = @JoinColumn(name = "id_empreendimento")
    )
    @Column(name = "url_imagem")
    private List<String> imagens = new ArrayList<>();
}