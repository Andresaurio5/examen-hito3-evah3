package examen.example.evah3.controller;


import examen.example.evah3.service.AulaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aula")
public class AulaController {

    @Autowired
    private AulaService aula;

    @GetMapping
    public String mostrar() {
        return aula.mostrar();
    }

    @GetMapping("/ocupados")
    public String ocupados() {
        return aula.contarOcupados();
    }

    @GetMapping("/ocupar")
    public String ocupar(@RequestParam int fila, @RequestParam int columna) {
        return aula.ocupar(fila, columna);
    }

    @GetMapping("/liberar")
    public String liberar(@RequestParam int fila, @RequestParam int columna) {
        return aula.liberar(fila, columna);
    }
}

