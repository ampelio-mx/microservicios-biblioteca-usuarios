package com.bibliotecausuariosms.service;

import com.bibliotecausuariosms.domain.EntidadUsuarios;
import com.bibliotecausuariosms.dto.DtoUsuariosRequest;
import com.bibliotecausuariosms.dto.DtoUsuariosResponse;
import com.bibliotecausuariosms.mapper.IMapperUsuarios;
import com.bibliotecausuariosms.repository.IDaoUsuarios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioUsuariosImplements implements IServicioUsuarios{

    @Autowired
    private IDaoUsuarios daoUsuarios;
    private IMapperUsuarios mapperUsuarios;

    public ServicioUsuariosImplements(IDaoUsuarios daoUsuarios, @Qualifier("IMapperUsuariosImpl") IMapperUsuarios mapperUsuarios) {
        this.daoUsuarios = daoUsuarios;
        this.mapperUsuarios = mapperUsuarios;
    }


    @Override
    public DtoUsuariosResponse guardarUsuario(DtoUsuariosRequest dtoUsuariosRequest) {
        EntidadUsuarios entidadUsuarios = mapperUsuarios.toEntidadUsuarios(dtoUsuariosRequest);
        EntidadUsuarios entidadUsuariosGuardada = daoUsuarios.save(entidadUsuarios);
        return  mapperUsuarios.toDto(entidadUsuariosGuardada);
    }

    @Override
    public DtoUsuariosResponse consultarUsuarioPorId(Integer id) {
        Optional<EntidadUsuarios> entidadUsuarios = daoUsuarios.findById(id);
        return mapperUsuarios.toDto(entidadUsuarios.get());
    }

    @Override
    public List<DtoUsuariosResponse> consutarUsuarios() {
        List<EntidadUsuarios> listaEntidadUsuarios = daoUsuarios.findAll();
        List<DtoUsuariosResponse> listaDtoUsuariosResponse = new ArrayList<>();

        for (EntidadUsuarios entidadUsuarios : listaEntidadUsuarios) {
            DtoUsuariosResponse dtoUsuarioResponse = mapperUsuarios.toDto(entidadUsuarios);
            listaDtoUsuariosResponse.add(dtoUsuarioResponse);
        }
        return listaDtoUsuariosResponse;
    }

    @Override
    public DtoUsuariosResponse actualizarUsuario(DtoUsuariosResponse dtoUsuariosResponse) {
        EntidadUsuarios entidadUsuarios = mapperUsuarios.toEntidadUsuarios(dtoUsuariosResponse);
        DtoUsuariosResponse dtoUsuariosResponseActualizado = mapperUsuarios.toDto(entidadUsuarios);
        daoUsuarios.save(entidadUsuarios);

        return dtoUsuariosResponseActualizado;
    }

    @Override
    public Boolean eliminarUsuario(int id) {
        if(daoUsuarios.existsById(id)) {
            daoUsuarios.deleteById(id);
            return true;
        }

        return false;
    }
}
