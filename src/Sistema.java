import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Sistema {

    Scanner sc;
    BufferedReader br;

    public Sistema() {
        sc = new Scanner(System.in);
        br = new BufferedReader(new InputStreamReader(System.in));
    }
    public static int menu(){
        Scanner sc = new Scanner(System.in);
        int opc;
        System.out.println("Seleccione una opcion:");
        System.out.println("1.Registrar Datos: ");
        System.out.println("2.Calcular FCM");
        System.out.println("3.Calcular IMC");
        System.out.println("4.Calcular Edad");
        System.out.println("5.Calcular Rango de FC esperada");
        System.out.println(">> ");
        opc = sc.nextInt();
        return opc;
    }
    public PerfilMedico crearPerfilMedico(){
        System.out.println("Ingrese el nombre: ");
        String nombre = sc.next();
        System.out.println("Ingrese el apellido");
        String apellido = sc.next();
        System.out.println("Ingrese el sexo: ");
        String sexo = sc.next();
        System.out.println("Ingrese anio de nacimiento: ");
       int anio = sc.nextInt();
        System.out.println("Ingrese mes de nacimiento: ");
        int mes = sc.nextInt();
        System.out.println("Ingrese dia de nacimiento: ");
        int dia = sc.nextInt();
        System.out.println("Ingrese el peso: ");
        double peso = sc.nextDouble();
        System.out.println("Ingrese la altura");
        double altura = sc.nextDouble();
        PerfilMedico perfilmedico = new PerfilMedico(nombre, apellido,sexo,anio,mes,dia,peso,altura);
        return perfilmedico;

    }
public void ImprimirDatos(PerfilMedico perfilmedico){
    System.out.println("Informacion Cliente: ");
    System.out.println("Nombre: " + perfilmedico.getNombre());
    System.out.println("Apellido: " + perfilmedico.getApellido());
    System.out.println("Sexo: "+ perfilmedico.getSexo());
    System.out.println("Año Nacimiento: " + perfilmedico.getAnio());
    System.out.println("Mes Nacimiento: " + perfilmedico.getMes());
    System.out.println("Dia Nacimiento: " + perfilmedico.getDia());
    System.out.println("Peso: " + perfilmedico.getPeso());
    System.out.println("Altura: " + perfilmedico.getAltura());

}
    public void imprimirFMC(PerfilMedico perfil) {
        System.out.println("\n>>> CÁLCULO DE FRECUENCIA CARDÍACA MÁXIMA");
        System.out.println("La FMC para " + perfil.getNombre() + " es: " + PerfilMedico.Salud() + " lpm.");
    }

    // Método para la Opción 3 del menú
    public void imprimirIMC(PerfilMedico perfil) {
        System.out.println("\n>>> CÁLCULO DE ÍNDICE DE MASA CORPORAL");
        // Usamos printf para que solo salgan 2 decimales
        System.out.printf("El IMC de %s es: %.2f%n", perfil.getNombre(), perfil.CalcularImc());
    }

    // Método para la Opción 4 del menú
    public void imprimirEdad(PerfilMedico perfil) {
        System.out.println("\n>>> CÁLCULO DE EDAD");
        System.out.println("La edad actual según la fecha de nacimiento es: " + perfil.calcularEdad() + " años.");
    }

    // Método para la Opción 5 del menú
    public void imprimirRangoFC(PerfilMedico perfil) {
        int fmc = perfil.calcularFMC();
        double min = fmc * 0.50;
        double max = fmc * 0.85;

        System.out.println("\n>>> RANGO DE FRECUENCIA CARDÍACA ESPERADA (50% - 85%)");
        System.out.printf("Rango mínimo: %.1f lpm%n", min);
        System.out.printf("Rango máximo: %.1f lpm%n", max);
    }
}
