package com.example.FitLifeTech.repository;

import com.example.FitLifeTech.model.Rutina;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

@Repository
public class RutinaRepository {

    private List<Rutina> listaRutina = new ArrayList<>();

    public Rutina guardarRutina(Rutina _rutina){
        listaRutina.add(_rutina);
        return _rutina;
    }

    public List<Rutina> listaRutinas(){
        return listaRutina;
    } 

    public Rutina obtenerPorId(int idRutina){

        for(Rutina _rutina:listaRutina){
            if(_rutina.getId()== idRutina){
                return _rutina;
            }
        }
        return null;
    }

    public Rutina modificarRutina(Rutina rutina){
        int idRutina =0;
        int idPosicion =0;
        
        for(int i = 0; i<listaRutina.size();i++)
        {
            if(listaRutina.get(i).getId() == rutina.getId())
            {
                idRutina = rutina.getId();
                idPosicion=i;
            }
        }
            Rutina rutinaActualizada = new Rutina();
            rutinaActualizada.setId(idRutina);
            rutinaActualizada.setUsuario(rutina.getUsuario());
            rutinaActualizada.setDuracion(rutina.getDuracion());
            rutinaActualizada.setIntensidad(rutina.getIntensidad());
            rutinaActualizada.setTipoEntrenamiento(rutina.getTipoEntrenamiento());
            rutinaActualizada.setFechaPlanificacion(rutina.getFechaPlanificacion());
            rutinaActualizada.setEstado(rutina.getEstado());

            listaRutina.set(idPosicion,rutinaActualizada);
            return rutinaActualizada;
    }

    public void eliminarRutina(int idRutina){
        listaRutina.removeIf(rutina -> rutina.getId() == idRutina);
    }

    public List<Rutina> ordenarPorFechaPlanificacion(){
        listaRutina.sort(Comparator.comparing(Rutina::getFechaPlanificacion));
        return listaRutina;

    }

    //Comodin
    public List<Rutina> ordenarPorIntensidad(){
        listaRutina.sort(Comparator.comparing(Rutina::getIntensidad));
        return listaRutina;
    }

    public List<Rutina> filtrarPorIntensidad(String intensidad){
        List<Rutina> listaFiltrada = new ArrayList<>();

        for(Rutina rutina : listaRutina){
            if(rutina.getIntensidad().equalsIgnoreCase(intensidad))
            {
                listaFiltrada.add(rutina);
            }
        }
        return listaFiltrada;
    }
}