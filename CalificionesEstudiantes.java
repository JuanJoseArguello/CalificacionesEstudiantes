import java.util.Scanner;

public class CalificionesEstudiantes {
    static double matriz[][]= new double[5][4];
    static double promedios[]=new double[5];
    static String nombres[]= new String[5]; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese el nombre del estudiante "+(i+1)+": ");
            nombres[i]= sc.nextLine(); 
        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese la nota de la evaluación " + (j + 1) + " del estudiante " + nombres[i] + ": ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        
        System.out.println("\nPromedios por estudiante: ");
        promedioEstudiantes();
        System.out.println("\nPromedios por materias: ");
        promedioMaterias();
        System.out.println("\n===RESULTADOS FINALES:===");
        mostrarMatriz();
        System.out.println();
        mejorPromedio();
    }

    static void mostrarMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print(nombres[i]+" ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }if (promedios[i]>=3.0) {
                System.out.print("  Aprobado\n");    
            }else{
                System.out.print("  Reprobado\n");    
            }
            
        }
    }

    static void promedioEstudiantes() {
        double total = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                total += matriz[i][j];
            }
            System.out.print("Estudiante " + nombres[i] + ": " + (total / matriz[i].length) + "\n");
            for (int j = 0; j < promedios.length; j++) {
                promedios[i] = total / matriz[i].length;
            }
            total = 0;
        }
    }

    static void promedioMaterias() {
        double total = 0;
        for (int i = 0; i < matriz[0].length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                total += matriz[j][i];
            }
            System.out.print("Evaluación " + (i + 1) + ": " + (total / matriz.length) + "\n");
            total = 0;
        }
    }

    static void mejorPromedio() {
        int posicion = 0;
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] > promedios[0]) {
                promedios[0] = promedios[i];
                posicion = i; 
            }
        }
        System.out.println("Mejor promedio es el estudiante " + nombres[posicion] + " con: " + promedios[0]);
    }
}
