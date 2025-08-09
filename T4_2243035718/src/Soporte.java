public class Soporte extends Empleado{
    private int telefono;

    public Soporte(int telefono) {
        this.telefono = telefono;
    }

    public Soporte(String categoria, String nombre, int numEmpleado, String rfc, int telefono) {
        super(categoria, nombre, numEmpleado, rfc);
        this.telefono = telefono;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    protected String getInfoEspecifica(){
        return "Personal de Soporte telefono= " + telefono;
    }

    @Override
    public String toString() {
        return "Personal de Soporte telefono= " + telefono + ", " + super.toString();
    }
}
