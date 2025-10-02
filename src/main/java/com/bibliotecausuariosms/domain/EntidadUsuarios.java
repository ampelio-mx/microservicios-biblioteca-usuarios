package com.bibliotecausuariosms.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Entity
@Table(name="usuariosbiblioteca")
@Data
public class EntidadUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "id_usuario")
    private int idUsuario;
    @Column(name="nombre_usuario")
    private String nombreUsuario;
    @Column(name="apellido_usuario")
    private String apellidoUsuario;
    @Column(name="telefono_usuario")
    private String telefonoUsuario;
    @Column(name="email_usuario")
    private String emailUsuario;


}
