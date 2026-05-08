package examen.example.evah3.service;


import examen.example.evah3.estructuras.ListaEstudiantes;
import examen.example.evah3.model.Estudiante;
import org.springframework.stereotype.Service;

@Service
public class EstudiantesService {

    private ListaEstudiantes lista = new ListaEstudiantes();

    public String agregar(int id, String nombre, double puntaje) {
        Estudiante est = new Estudiante(id, nombre, puntaje);
        lista.insertar(est);
        return "Estudiante '" + nombre + "' agregado con puntaje " + puntaje;
    }

    public String mostrar() {
        return lista.mostrar();
    }

    public String ordenados() {
        return lista.ordenarAprobados();
    }

    public String buscar(String nombre) {
        return lista.buscar(nombre);
    }
}
