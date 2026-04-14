public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int anio;
    private int mes;
    private int dia;
    private double peso;
    private double altura;

    // Constructor
    public PerfilMedico(String nombre, String apellido, String sexo, int anio, int mes, int dia, double peso, double altura) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.anio = anio;
        this.mes = mes;
        this.dia = dia;
        this.peso = peso;
        this.altura = altura;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getSexo() { return sexo; }
    public int getAnio() { return anio; }
    public int getMes() { return mes; }
    public int getDia() { return dia; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }

    // Métodos de Cálculo
    public int calcularEdad() {
        int anioActual = 2026;
        int mesActual = 4;
        int diaActual = 7;
        int fechaActualDias = anioActual * 365 + mesActual * 30 + diaActual;
        int fechaNacimientoDias = this.anio * 365 + this.mes * 30 + this.dia;
        return (fechaActualDias - fechaNacimientoDias) / 365;
    }

    public int calcularFMC() {
        return 220 - calcularEdad();
    }

    public double calcularIMC() {
        return this.peso / (this.altura * this.altura);
    }
}
