package examen.example.evah3.estructuras;


import examen.example.evah3.model.Estudiante;

public class Nodo {

    public Estudiante est;
    public Nodo siguiente;

    public Nodo(Estudiante est) {
        this.est = est;
        this.siguiente = null;
    }
}