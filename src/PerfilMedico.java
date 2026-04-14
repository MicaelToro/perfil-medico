public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int anio;
    private int mes;
    private int dia;
    private double peso;
    private double altura;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public PerfilMedico(String nombre, String apellido, String sexo, int anio, int mes, int dia, double peso, double altura){
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.anio = anio;
        this.mes = mes;
        this.dia = dia;
        this.peso = peso;
        this.altura = altura;
    }

public int calcularEdad(){
int anioActual = 2026;
int mesActual = 4;
int diaActual = 7;
    int fechaActualDias = anioActual * 365 + mesActual * 30 + diaActual;
    int fechaNacimientoDias = this.anio * 365 + this.mes * 30 + this.dia;
    int edadDias = fechaActualDias - fechaNacimientoDias;

    int edad = edadDias / 365;
    return edad;
}
public class Salud(){
        private int edad;
        public Salud(int edad){
            this.edad = edad;
        }
        public int calcularFMC(){
            return 220 - this.edad;
        }
        public void MostrarRangoEsperado(){
            int fmc = calcularFMC();

            double rangoMin = fmc * 0.50;
            double rangoMax = fmc * 0.85;


        }
}

public double CalcularImc(){
        return this.peso / (this.altura*this.altura);

}
}
