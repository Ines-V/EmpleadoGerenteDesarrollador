public class Gerente extends Empleado {
    private double bono;

    //Constructor
    public Gerente(String nombre, double salario, String departamento, double bono) {
        super(nombre, salario, departamento);
        this.bono = bono;
    }

    public double calcularSalarioTotal(){
        return getSalario()+bono;
    }

    //Getter y setter
    public double getBono() {
        return bono;
    }

    public void setBono(double bono) {
        this.bono = bono;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono: "+bono+"€. Salario total: "+calcularSalarioTotal()+"€.");
    }
}
