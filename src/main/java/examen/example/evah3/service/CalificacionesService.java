package examen.example.evah3.service;

import org.springframework.stereotype.Service;

@Service
public class CalificacionesService {

    private double[] cal = new double[10];
    private int count = 0;

    public String agregar(double val) {
        if (count >= 10) {
            return "El arreglo esta lleno (maximo 10 notas)";
        }
        cal[count] = val;
        count++;
        return "Nota " + val + " agregada en posicion " + (count - 1);
    }

    public String mostrarTodas() {
        if (count == 0) {
            return "No hay notas cargadas";
        }
        String res = "Notas cargadas: ";
        for (int i = 0; i < count; i++) {
            res = res + cal[i];
            if (i < count - 1) {
                res = res + ", ";
            }
        }
        return res;
    }

    public String promedio() {
        if (count == 0) {
            return "No hay notas para calcular promedio";
        }
        double suma = 0;
        for (int i = 0; i < count; i++) {
            suma = suma + cal[i];
        }
        double prom = suma / count;
        return "Promedio: " + prom;
    }

    public String max() {
        if (count == 0) {
            return "No hay notas cargadas";
        }
        double mayor = cal[0];
        for (int i = 1; i < count; i++) {
            if (cal[i] > mayor) {
                mayor = cal[i];
            }
        }
        if (mayor > 10) {
            return "Nota mayor a 10: " + mayor;
        } else {
            return "Ninguna nota es mayor a 10. Mayor nota encontrada: " + mayor;
        }
    }

    public String min() {
        if (count == 0) {
            return "No hay notas cargadas";
        }
        double menor = cal[0];
        for (int i = 1; i < count; i++) {
            if (cal[i] < menor) {
                menor = cal[i];
            }
        }
        if (menor < 5) {
            return "Nota menor a 5: " + menor;
        } else {
            return "Ninguna nota es menor a 5. Menor nota encontrada: " + menor;
        }
    }
}
