package examen.example.evah3.service;

import org.springframework.stereotype.Service;

@Service
public class AulaService {

    private int[][] mat = new int[5][5];

    public AulaService() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                mat[i][j] = 1;
            }
        }
    }

    public String mostrar() {
        String res = "Matriz del aula (0=ocupado, 1=libre):\n";
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                res = res + mat[i][j] + " ";
            }
            res = res + "\n";
        }
        return res;
    }

    public String ocupar(int fila, int col) {
        if (fila < 0 || fila >= 5 || col < 0 || col >= 5) {
            return "Posicion invalida";
        }
        if (mat[fila][col] == 0) {
            return "El asiento ya esta ocupado";
        }
        mat[fila][col] = 0;
        return "Asiento [" + fila + "][" + col + "] ocupado";
    }

    public String liberar(int fila, int col) {
        if (fila < 0 || fila >= 5 || col < 0 || col >= 5) {
            return "Posicion invalida";
        }
        if (mat[fila][col] == 1) {
            return "El asiento ya estaba libre";
        }
        mat[fila][col] = 1;
        return "Asiento [" + fila + "][" + col + "] liberado";
    }

    public String contarOcupados() {
        int cont = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (mat[i][j] == 0) {
                    cont++;
                }
            }
        }
        return "Asientos ocupados: " + cont;
    }
}
