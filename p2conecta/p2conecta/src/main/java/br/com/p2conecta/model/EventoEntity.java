package br.com.p2conecta.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_evento")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_evento")
    private Long id;

    @Column(length = 100, nullable = false)
    private String nome;

    @Column(nullable = false)
    private LocalDate data;

    @Column(length = 150, nullable = false)
    private String local;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "id_administrador", nullable = false)
    private AdministradorEntity administrador;

    @ElementCollection
    @CollectionTable(
            name = "tb_evento_imagens",
            joinColumns = @JoinColumn(name = "id_evento")
    )
    @Column(name = "url_imagem")
    private List<String> imagens = new ArrayList<>();
}
