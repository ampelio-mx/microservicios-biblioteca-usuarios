package com.bibliotecausuariosms.service;

import com.bibliotecausuariosms.domain.EntidadUsuarios;
import com.bibliotecausuariosms.dto.DtoUsuariosRequest;
import com.bibliotecausuariosms.dto.DtoUsuariosResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IServicioUsuarios {

    DtoUsuariosResponse guardarUsuario(DtoUsuariosRequest dtoUsuariosRequest);

    DtoUsuariosResponse consultarUsuarioPorId(Integer id);
    List<DtoUsuariosResponse> consutarUsuarios();

    DtoUsuariosResponse actualizarUsuario(DtoUsuariosResponse dtoUsuariosResponse);

    Boolean eliminarUsuario(int id);


}
