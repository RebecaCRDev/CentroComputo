package com.centrocomputo.service;

import com.centrocomputo.dao.UsuarioDAO;
import com.centrocomputo.model.Usuario;

public class AuthService {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario autenticar(String username, String password) {
        return usuarioDAO.login(username, password);
    }
}