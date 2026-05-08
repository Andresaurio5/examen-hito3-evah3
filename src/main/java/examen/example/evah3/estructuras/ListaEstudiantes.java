package examen.example.evah3.estructuras;


import examen.example.evah3.model.Estudiante;

public class ListaEstudiantes {

    private Nodo cabeza;

    public ListaEstudiantes() {
        cabeza = null;
    }

    public void insertar(Estudiante est) {
        Nodo nuevo = new Nodo(est);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public String mostrar() {
        if (cabeza == null) {
            return "La lista esta vacia";
        }
        String res = "Estudiantes:\n";
        Nodo actual = cabeza;
        while (actual != null) {
            res = res + "ID: " + actual.est.id + " | Nombre: " + actual.est.nombre + " | Puntaje: " + actual.est.puntaje + "\n";
            actual = actual.siguiente;
        }
        return res;
    }

    public String buscar(String nombre) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.est.nombre.equalsIgnoreCase(nombre)) {
                return "Encontrado -> ID: " + actual.est.id + " | Nombre: " + actual.est.nombre + " | Puntaje: " + actual.est.puntaje;
            }
            actual = actual.siguiente;
        }
        return "Estudiante '" + nombre + "' no encontrado";
    }

    public String ordenarAprobados() {
        // Primero contamos cuantos aprobados hay (puntaje >= 60)
        int n = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.est.puntaje >= 60) {
                n++;
            }
            actual = actual.siguiente;
        }

        if (n == 0) {
            return "No hay estudiantes aprobados";
        }

        // Copiamos los aprobados a un arreglo temporal
        Estudiante[] arr = new Estudiante[n];
        int idx = 0;
        actual = cabeza;
        while (actual != null) {
            if (actual.est.puntaje >= 60) {
                arr[idx] = actual.est;
                idx++;
            }
            actual = actual.siguiente;
        }

        // Ordenamos de mayor a menor con burbuja
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].puntaje < arr[j + 1].puntaje) {
                    Estudiante temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        String res = "Aprobados ordenados de mayor a menor puntaje:\n";
        for (int i = 0; i < n; i++) {
            res = res + "ID: " + arr[i].id + " | Nombre: " + arr[i].nombre + " | Puntaje: " + arr[i].puntaje + "\n";
        }
        return res;
    }
}