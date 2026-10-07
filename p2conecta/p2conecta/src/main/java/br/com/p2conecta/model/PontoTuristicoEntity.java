package br.com.p2conecta.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_ponto_turistico")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PontoTuristicoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ponto_turistico")
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(length = 200, nullable = false)
    private String localizacao;
}
