package com.bibliotecausuariosms.controller;

import com.bibliotecausuariosms.dto.DtoUsuariosRequest;
import com.bibliotecausuariosms.dto.DtoUsuariosResponse;
import com.bibliotecausuariosms.service.IServicioUsuarios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class ControladorUsuarios {

    @Autowired
    private IServicioUsuarios servicioUsuarios;

    public ControladorUsuarios(IServicioUsuarios servicioUsuarios) {
        this.servicioUsuarios = servicioUsuarios;
    }

    @PostMapping("/guardar-usuario")
    public ResponseEntity<?> guardarUsuario(@RequestBody DtoUsuariosRequest usuarioRequest) {

        try {
            DtoUsuariosResponse dtoUsuariosResponse = servicioUsuarios.guardarUsuario(usuarioRequest);
            return ResponseEntity.ok(dtoUsuariosResponse);
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al guardar los datos" + e.getMessage());
        }
    }

    //endpoint para feingclient
    @GetMapping("/listar-por-id-feing/{idUsuario}")
    public DtoUsuariosResponse consultarPorIdFeing(@PathVariable("idUsuario") int idUsuario) {

        DtoUsuariosResponse dtoUsuariosResponse = servicioUsuarios.consultarUsuarioPorId(idUsuario);
        return dtoUsuariosResponse;

    }


    @GetMapping("/listar-por-id/{idUsuario}")
    public ResponseEntity<?> consultarPorId(@PathVariable("idUsuario") int idUsuario) {
        try {
            DtoUsuariosResponse dtoUsuariosResponse = servicioUsuarios.consultarUsuarioPorId(idUsuario);
            return ResponseEntity.ok(dtoUsuariosResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al consultar los datos del usuario" + e.getMessage());
        }
    }
}
