public class TestEmpleado {
    public static void main(String[] args) {
        Gerente gerente=new Gerente("Juan",1200,"tecnologia", 0.5);
        Desarrollador desarrollador=new Desarrollador("Lucia",1150, "informatica","Python");

        System.out.println(gerente);

        System.out.println("/////");

        System.out.println(desarrollador);
    }
}
