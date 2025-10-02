package com.bibliotecausuariosms.mapper;

import com.bibliotecausuariosms.domain.EntidadUsuarios;
import com.bibliotecausuariosms.dto.DtoUsuariosRequest;
import com.bibliotecausuariosms.dto.DtoUsuariosResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IMapperUsuarios {

DtoUsuariosResponse toDto(EntidadUsuarios entidadUsuarios);

EntidadUsuarios toEntidadUsuarios(DtoUsuariosRequest dtoUsuariosRequest);
EntidadUsuarios toEntidadUsuarios(DtoUsuariosResponse dtoUsuariosResponse);

}
