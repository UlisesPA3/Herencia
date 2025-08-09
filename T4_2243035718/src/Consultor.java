public class Consultor extends Empleado{

    private String proyecto;

    public Consultor() {
    }

    public Consultor(String categoria, String nombre, int numEmpleado, String rfc, String proyecto) {
        super(categoria, nombre, numEmpleado, rfc);
        this.proyecto = proyecto;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
    }

    @Override
    protected String getInfoEspecifica(){
        return "Consultor Proyecto= " + proyecto;
    }

    @Override
    public String toString() {
        return "Consultor proyecto= " + proyecto + ", " + super.toString();
    }
}
