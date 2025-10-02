package com.bibliotecausuariosms.repository;

import com.bibliotecausuariosms.domain.EntidadUsuarios;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDaoUsuarios extends JpaRepository<EntidadUsuarios, Integer> {
}
