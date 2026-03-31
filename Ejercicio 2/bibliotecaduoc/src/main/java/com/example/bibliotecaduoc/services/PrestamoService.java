package com.example.bibliotecaduoc.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bibliotecaduoc.model.Prestamo;
import com.example.bibliotecaduoc.repository.PrestamoRepository;

@Service
public class PrestamoService {

@Autowired
private PrestamoRepository repo;

public List<Prestamo> listar(){
    return repo.listar();
}
public Prestamo guardar(Prestamo p){
    return repo.guardar(p);
}
public String obtener(int id){
    Prestamo p = repo.buscar(id);
    if(p!= null){
        return "Run:"+ p.getRunSolicitante()+
        "Fecha solicitud"+ p.getFechaSolicitud()+
        "Fecha entrega "+ p.getFechaEntrega();
    }
    return "No encontre prestamo";
}

public void  eliminar(int id){
    repo.eliminar(id);
}



}









