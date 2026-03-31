package com.example.bibliotecaduoc.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.bibliotecaduoc.model.Prestamo;

@Repository
public class PrestamoRepository {
private List<Prestamo> lista =new ArrayList<>();

    public List<Prestamo> listar(){
        return lista;
    }
    public Prestamo guardar(Prestamo p){
        lista.add(p);
        return p;
    }
    public Prestamo buscar(int id){
            for (Prestamo p: lista){
                if(p.getIdPrestamo()==id){
                    return p;
                }
            }
            return null;
        }


        public void eliminar(int id ){
            for (int i = 0; i<lista.size(); i++){
                if (lista.get(i).getIdPrestamo()==id){
                    lista.remove(i);
                    break;
                }

            }
        }

}
