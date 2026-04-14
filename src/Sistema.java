import java.util.Scanner;

public class Sistema {
    Scanner sc;

    public Sistema() {
        sc = new Scanner(System.in);
    }

    public static int menu() {
        Scanner scMenu = new Scanner(System.in);
        System.out.println("\n--- MENÚ MÉDICO ---");
        System.out.println("1. Registrar Datos");
        System.out.println("2. Calcular FMC");
        System.out.println("3. Calcular IMC");
        System.out.println("4. Calcular Edad");
        System.out.println("5. Calcular Rango de FC esperada");
        System.out.println("6. Salir");
        System.out.print(">> ");
        return scMenu.nextInt();
    }

    public PerfilMedico crearPerfilMedico() {
        System.out.print("Ingrese el nombre: ");
        String nombre = sc.next();
        System.out.print("Ingrese el apellido: ");
        String apellido = sc.next();
        System.out.print("Ingrese el sexo: ");
        String sexo = sc.next();
        System.out.print("Ingrese año de nacimiento: ");
        int anio = sc.nextInt();
        System.out.print("Ingrese mes de nacimiento: ");
        int mes = sc.nextInt();
        System.out.print("Ingrese día de nacimiento: ");
        int dia = sc.nextInt();
        System.out.print("Ingrese el peso (kg): ");
        double peso = sc.nextDouble();
        System.out.print("Ingrese la altura (m): ");
        double altura = sc.nextDouble();

        return new PerfilMedico(nombre, apellido, sexo, anio, mes, dia, peso, altura);
    }

    public void imprimirFMC(PerfilMedico perfil) {
        System.out.println("\n>>> CÁLCULO DE FRECUENCIA CARDÍACA MÁXIMA");
        System.out.println("La FMC para " + perfil.getNombre() + " es: " + perfil.calcularFMC() + " lpm.");
    }

    public void imprimirIMC(PerfilMedico perfil) {
        System.out.println("\n>>> CÁLCULO DE ÍNDICE DE MASA CORPORAL");
        System.out.printf("El IMC de %s %s es: %.2f%n", perfil.getNombre(), perfil.getApellido(), perfil.calcularIMC());
    }

    public void imprimirEdad(PerfilMedico perfil) {
        System.out.println("\n>>> CÁLCULO DE EDAD");
        System.out.println("La edad de " + perfil.getNombre() + " es: " + perfil.calcularEdad() + " años.");
    }

    public void imprimirRangoFC(PerfilMedico perfil) {
        int fmc = perfil.calcularFMC();
        System.out.println("\n>>> RANGO DE FRECUENCIA CARDÍACA ESPERADA (50% - 85%)");
        System.out.printf("Rango: %.1f - %.1f lpm%n", (fmc * 0.5), (fmc * 0.85));
    }
}
