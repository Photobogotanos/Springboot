package com.databases.senadb.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.databases.senadb.models.Usuario;
import com.databases.senadb.repositories.UsuarioRepository;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class UsuarioController {

    //Repostorios
    private final UsuarioRepository usrepo;

    public UsuarioController(UsuarioRepository usrepo){
        this.usrepo = usrepo;
    }

    @GetMapping("/")
    public String Inicio() {
        return new String( "Inicio desde el controlador");
    }
    
//Leer todos los datos
    @GetMapping("/users")
    public List<Usuario> ListaUsers(){
        return usrepo.findAll();
    }


//Leer por id
@GetMapping("/{id}")
public String ObtenerUsuarioId(@PathVariable Long id) {
    return usrepo.findById(id).orElseThrow(()-> new RuntimeException("Usuario no encontrado")).toString();
}

//Agregar usuario 
@PostMapping("/crear")
public Usuario CrearUsuario(@RequestBody Usuario usuario) {
    return usrepo.save(usuario);
}


}
