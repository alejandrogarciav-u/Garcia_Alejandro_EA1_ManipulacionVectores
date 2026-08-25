import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("EA1 - MANIPULACION DE VECTORES EN JAVA");
        System.out.println("Estudiante: Alejandro Garcia");
        System.out.println("==========================================");
// 1. CREACION Y LLENADO DEL VECTOR
int[] vector = new int[15];

System.out.println("\n--- INGRESO DE VALORES ---");
System.out.println("Ingrese 15 numeros enteros entre 10 y 100.");

for (int i = 0; i < vector.length; i++) {

    int numero;

    do {
        System.out.print("Ingrese el numero " + (i + 1) + ": ");
        numero = scanner.nextInt();

        if (numero < 10 || numero > 100) {
            System.out.println("Error: el numero esta fuera del rango.");
            System.out.println("Debe ingresar un numero entre 10 y 100.");
        }

    } while (numero < 10 || numero > 100);

    vector[i] = numero;
}


// MOSTRAR LOS VALORES DEL VECTOR
System.out.println("\n--- VALORES DEL VECTOR ---");

for (int i = 0; i < vector.length; i++) {
    System.out.println("Posicion " + i + ": " + vector[i]);
}
// 2. BUSCAR UN VALOR EN EL VECTOR
System.out.println("\n--- BUSCAR UN VALOR ---");
System.out.print("Ingrese el numero que desea buscar: ");
int buscar = scanner.nextInt();

boolean encontrado = false;

int mayor = vector[0];
int menor = vector[0];

for (int i = 0; i < vector.length; i++) {

    // Buscar el valor
    if (vector[i] == buscar) {
        System.out.println("El numero " + buscar + " se encuentra en la posicion " + i);
        encontrado = true;
    }

    // Determinar mayor y menor
    if (vector[i] > mayor) {
        mayor = vector[i];
    }

    if (vector[i] < menor) {
        menor = vector[i];
    }
}

if (!encontrado) {
    System.out.println("El numero " + buscar + " no se encuentra en el vector.");
}

System.out.println("\n--- MAYOR Y MENOR ---");
System.out.println("Valor mayor: " + mayor);
System.out.println("Valor menor: " + menor);
     
// 3. IDENTIFICAR MULTIPLOS DE UN NUMERO
System.out.println("\n--- MULTIPLOS DE UN NUMERO ---");
System.out.print("Ingrese el numero X: ");
int x = scanner.nextInt();

if (x == 0) {
    System.out.println("No se puede calcular multiplos de 0.");
} else {

    boolean hayMultiplos = false;

    System.out.println("Multiplos de " + x + " encontrados:");

    for (int i = 0; i < vector.length; i++) {

        if (vector[i] % x == 0) {
            System.out.println(vector[i]);
            hayMultiplos = true;
        }
    }

    if (!hayMultiplos) {
        System.out.println("No hay multiplos de " + x + " en el vector.");
    }
}// 4. CALCULAR LA SUMA DE TODOS LOS VALORES
System.out.println("\n--- SUMA TOTAL ---");

int suma = 0;

for (int i = 0; i < vector.length; i++) {
    suma = suma + vector[i];
}

System.out.println("La suma total de los valores es: " + suma);

// 5. CREAR NUEVO VECTOR CON NUMEROS POR ENCIMA DEL PROMEDIO
System.out.println("\n--- NUMEROS POR ENCIMA DEL PROMEDIO ---");

double promedio = (double) suma / vector.length;

System.out.println("Promedio: " + promedio);

// Crear un nuevo vector
int[] vectorMayores = new int[vector.length];
int cantidadMayores = 0;

// Buscar los valores mayores que el promedio
for (int i = 0; i < vector.length; i++) {

    if (vector[i] > promedio) {
        vectorMayores[cantidadMayores] = vector[i];
        cantidadMayores++;
    }
}

if (cantidadMayores == 0) {

    System.out.println("No hay numeros mayores que el promedio.");

} else {

    System.out.println("Numeros mayores que el promedio:");

    for (int i = 0; i < cantidadMayores; i++) {
        System.out.println(vectorMayores[i]);
    }

    System.out.println("Cantidad de numeros por encima del promedio: " + cantidadMayores);
}


scanner.close();
    }
}