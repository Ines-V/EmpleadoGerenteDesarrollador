public class Desarrollador extends Empleado{
    private String lenguajeProgramacion;

    //Constructor
    public Desarrollador(String nombre, double salario, String departamento, String lenguajeProgramacion) {
        super(nombre, salario, departamento);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    //Getter y setter
    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    public void setLenguajeProgramacion(String lenguajeProgramacion) {
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    //Metodo mostrar información
    @Override
    public void mostrarInformacion() {
        System.out.println("Clase Desarrollador.");
        super.mostrarInformacion();
        System.out.println("Lenguaje de programacion: "+lenguajeProgramacion);
    }
}
