package com.blumbit.supermercado.repository;

import java.util.Optional;

import org.springframework.data.repository.ListCrudRepository;

import com.blumbit.supermercado.entity.Usuario;

public interface UsuarioRepository extends ListCrudRepository<Usuario, Long>{


    Optional<Usuario> findByDocumentoIdentidad(String documentoIdentidad);


    @Query("SELECT u FROM Usuario u WHERE u.email = ?1", nativeQuery = true)
    List<Usuario> findUsuarioCustom();

}




