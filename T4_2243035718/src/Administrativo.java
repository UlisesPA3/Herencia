public class Administrativo extends Empleado{

    private String email;

    public Administrativo() {
    }

    public Administrativo(String email) {
        this.email = email;
    }

    public Administrativo(String categoria, String nombre, int numEmpleado, String rfc, String email) {
        super(categoria, nombre, numEmpleado, rfc);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    protected String getInfoEspecifica(){
        return "Administrativo Email=" + email;
    }

    @Override
    public String toString() {
        return "Administrativo Email=" + email + ", " + super.toString();
    }
}
