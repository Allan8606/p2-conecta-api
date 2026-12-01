package br.com.p2conecta.model;


import br.com.p2conecta.enuns.Role;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "tb_empreendedor")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmpreendedorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empreendedor")
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false, length = 255)
    private String senha;

    @OneToMany(mappedBy = "empreendedor")
    private Set<EmpreendimentoEntity> empreendimentos;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

}
