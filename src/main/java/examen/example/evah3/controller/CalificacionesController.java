package examen.example.evah3.controller;


import examen.example.evah3.service.CalificacionesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notas")
public class CalificacionesController {

    @Autowired
    private CalificacionesService cal;

    @GetMapping("/agregar")
    public String agregar(@RequestParam double valor) {
        return cal.agregar(valor);
    }

    @GetMapping
    public String mostrar() {
        return cal.mostrarTodas();
    }

    @GetMapping("/promedio")
    public String promedio() {
        return cal.promedio();
    }

    @GetMapping("/max")
    public String max() {
        return cal.max();
    }

    @GetMapping("/min")
    public String min() {
        return cal.min();
    }
}

