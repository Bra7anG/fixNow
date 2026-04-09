package com.FixNow.FixNow.controller;

import com.FixNow.FixNow.model.Incidencia;
import com.FixNow.FixNow.service.IncidenciaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//le indicamos que es nuestro controlador
@RestController
//le ponemos la url con el rquest mapping
@RequestMapping("/api/v1/incidencia")
public class IncidenciaController {
    //inyectamos el service
    private final IncidenciaService incidenciaService;
    //hacemos su constructor
    public IncidenciaController(IncidenciaService incidenciaService) {

        this.incidenciaService = incidenciaService;
    }
    //metodo para obtener todas las incidencias guardadas
    @GetMapping
    public ResponseEntity<?> obtenerIncidencias() {
        try{
            List<Incidencia> in = incidenciaService.obtenerIncidencias();
            return ResponseEntity.ok(in);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: no se han podido obtener las incidencias");
        }
    }
    //obtener una incidencia por id
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerIncidenciaPorId(@Valid @PathVariable Integer id) {
        try {
            Incidencia in = incidenciaService.obtenerPorId(id);
            if(in == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("error: no se han podido encontrar el id la incidencia");
            }
            return ResponseEntity.ok(in);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: no se ha podido obtener la incidencia");
        }
    }
    //filtrar por estado
    //para hacer la busqueda de la incidencia por el estado colocamos esto en la url: /estado?estado=aqui colocamos el estado que queremos true o false
    @GetMapping("/estado")
    public ResponseEntity<?> obtenerPorEstado(@RequestParam boolean estado) {
        try{
            List<Incidencia> in = incidenciaService.obtenerPorEstado(estado);
            if(in.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("estado de incidencia no encontrado");
            }
            return ResponseEntity.ok(in);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: no se han podido obtener las incidencias con el estado especificado");
        }
    }
    //guardar una incidencia
    @PostMapping
    public ResponseEntity<?> guardarIncidencia(@Valid @RequestBody Incidencia incidencia) {
        try {
            if(incidencia.getTitulo()==null||incidencia.getDescripcion()==null||incidencia.getPrioridad()==null||incidencia.getFechaRegistro()==null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error los campos no pueden estar vacios");
            }
            if(incidenciaService.existePorId(incidencia.getId())) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error: el id de la incidencia ya existe");
            }
            Incidencia inc = incidenciaService.guardar(incidencia);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("incidencia guardada con exito");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: no se ha podido guardar la incidencia");
        }
    }
    //actualizar una incidencia pasandole el id
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarIncidencia(@PathVariable Integer id, @Valid @RequestBody Incidencia incidencia) {
        try {
            if(incidencia.getId() == null||incidencia.getTitulo()==null||incidencia.getDescripcion()==null||incidencia.getPrioridad()==null||incidencia.getFechaRegistro()==null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error: error los campos no pueden estar vacios");
            }
            if(incidenciaService.existePorId(id)) {
                Incidencia in = incidenciaService.actualizar(incidencia);
                return ResponseEntity.ok(in);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("error: id de incidencia no encontrada");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: no se ha podido actualizar la incidencia");
        }
    }
    //eliminarla por el id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarIncidencia(@PathVariable Integer id) {
        try {
            if(!incidenciaService.existePorId(id)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("error: incidencia no existente");
            }
            incidenciaService.eliminarPorId(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error: no se han podido borrar las incidencias con el id especificado");
        }
    }

}
