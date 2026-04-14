//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Sistema sis = new Sistema();
        PerfilMedico v1 = null; // Iniciamos en null
        int opc = 0;

        while (opc != 6) {
            opc = Sistema.menu();

            if (opc >= 2 && opc <= 5 && v1 == null) {
                System.out.println("¡ERROR! Primero debes registrar los datos (Opción 1).");
                continue;
            }

            switch (opc) {
                case 1:
                    v1 = sis.crearPerfilMedico();
                    System.out.println("Datos registrados correctamente.");
                    break;
                case 2:
                    sis.imprimirFMC(v1);
                    break;
                case 3:
                    sis.imprimirIMC(v1);
                    break;
                case 4:
                    sis.imprimirEdad(v1);
                    break;
                case 5:
                    sis.imprimirRangoFC(v1);
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}