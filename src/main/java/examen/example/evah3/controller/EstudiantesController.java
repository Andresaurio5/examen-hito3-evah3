package examen.example.evah3.controller;


import examen.example.evah3.service.EstudiantesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estudiantes")
public class EstudiantesController {

    @Autowired
    private EstudiantesService srv;

    @GetMapping("/agregar")
    public String agregar(@RequestParam int id, @RequestParam String nombre, @RequestParam double puntaje) {
        return srv.agregar(id, nombre, puntaje);
    }

    @GetMapping
    public String mostrar() {
        return srv.mostrar();
    }

    @GetMapping("/ordenados")
    public String ordenados() {
        return srv.ordenados();
    }

    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre) {
        return srv.buscar(nombre);
    }
}
