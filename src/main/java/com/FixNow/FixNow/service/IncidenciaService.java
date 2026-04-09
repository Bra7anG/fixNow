package com.FixNow.FixNow.service;

import com.FixNow.FixNow.model.Incidencia;
import com.FixNow.FixNow.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
//indicamos que es el service
@Service
public class IncidenciaService {
    //llamamos al repositorio para los inicializar los metodos
    private final IncidenciaRepository incidenciaRepository;
    //construimos el constructor para el repository
    public IncidenciaService(IncidenciaRepository incidenciaRepository) {
        this.incidenciaRepository = incidenciaRepository;
    }
    //listamos las incidencias guardadas para eso usamos el .findAll();
    public List<Incidencia> obtenerIncidencias() {

        return incidenciaRepository.findAll();
    }
    //metodo para obtener una incidencia por el id
    //usamos el optional para que sepa que puede que no lo encuentre
    public Incidencia obtenerPorId(Integer id) {
        Optional<Incidencia> in = incidenciaRepository.findById(id);
        return in.orElse(null);
    }
    //metodo para guardar la incidencia
    public Incidencia guardar(Incidencia incidencia) {

        return incidenciaRepository.save(incidencia);
    }
    //metodo para actualizar una incidencia
    public Incidencia actualizar(Incidencia incidencia) {
        if (incidencia.getId() != null&& incidenciaRepository.existsById(incidencia.getId())) {
            return incidenciaRepository.save(incidencia);
        }
        return null;
    }
    //obtener incidencias por estado para ello le pasamos el dato del boolean y
    // le incluimos lo que definimos en el repository
    public List<Incidencia> obtenerPorEstado(boolean estado) {

        return incidenciaRepository.findByEstado(estado);
    }
    //metodo para identificar si existe el id de una incidencia
    public boolean existePorId(Integer id) {

        return incidenciaRepository.existsById(id);
    }
    //metodo para eliminar por id una incidencia
    public void eliminarPorId(Integer id) {

        incidenciaRepository.deleteById(id);
    }
}
