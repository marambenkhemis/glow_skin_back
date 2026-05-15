package com.glowskin.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "utilisateurs")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype")
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME,property = "role")
@JsonSubTypes({
        @JsonSubTypes.Type(value=Administrateur.class,name="ADMIN"),
        @JsonSubTypes.Type(value=Client.class,name="CLIENT"),
        @JsonSubTypes.Type(value=Preparateur.class,name="PREPARATEUR"),
        @JsonSubTypes.Type(value=Livreur.class,name="LIVREUR"),

})
public abstract class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    @Column(unique = true)
    private String email;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private boolean actif=true;

    public abstract String getRole();
}
