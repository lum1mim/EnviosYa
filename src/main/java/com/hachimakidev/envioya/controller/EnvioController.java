package com.hachimakidev.envioya.controller;

import java.util.List;

import com.hachimakidev.envioya.dao.EnvioDAO;
import com.hachimakidev.envioya.model.Envio;

public class EnvioController {
    private EnvioDAO dao;

    public EnvioController(){
        this.dao = new EnvioDAO();
    }

    public List<Envio> listaEnvios(){
        return dao.obtenerTodo();
    }

    public void agregarEnvio(Envio envio){
        if(envio != null){
            dao.insertarDatos(envio);
        }
    }

    public void actualizar(Envio envio){
        if(envio != null && envio.getId() > 0){
            dao.actualizar(envio);
        }
    }

    public void eliminar(int id){
        if (id > 0){
            dao.eliminar(id);
        }
    }
}

