/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EDOs;

/**
 *
 * @author Carde
 */
public class MetodoEuler {
       public static double evaluarFuncion(double x, double y) {
        return x - y; // f(x, y) = x - y
    }

    // Solución exacta: y = x - 1 + 2e^(-x)
    public static double solucionExacta(double x) {
        return x - 1 + 2 * Math.exp(-x);
    }

    public static void main(String[] args) {
        double x0 = 0.0;
        double y0 = 1.0;
        double h = 0.1; // Variar: 0.1, 0.05, 0.01
        double xFinal = 0.3;

        int nPasos = (int) Math.round((xFinal - x0) / h);
        double x = x0;
        double y = y0;

        System.out.println("n\t x_n\t y_n (Euler)\t y_exacta\t error");
        System.out.println("-----------------------------------------------------");
        System.out.printf("%d\t %.4f\t %.6f\t %.6f\t %.6f\n",
                0, x, y, solucionExacta(x), Math.abs(solucionExacta(x) - y));

        for (int i = 0; i < nPasos; i++) {
            double pendiente = evaluarFuncion(x, y); // f_n
            y = y + h * pendiente;                   // y_{n+1}
            x = x0 + (i + 1) * h;                    // x_{n+1}
            double exacta = solucionExacta(x);
            System.out.printf("%d\t %.4f\t %.6f\t %.6f\t %.6f\n",
                    i + 1, x, y, exacta, Math.abs(exacta - y));
        }
    }
}
