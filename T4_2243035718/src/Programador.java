import java.util.ArrayList;

public class Programador extends Empleado {
    private ArrayList<String> lenguajes;

    public Programador() {
    }

    public Programador(String categoria, String nombre, int numEmpleado, String rfc, ArrayList<String> lenguajes) {
        super(categoria, nombre, numEmpleado, rfc);
        this.lenguajes = lenguajes != null ? new ArrayList<>(lenguajes) : new ArrayList<>();
    }

    public ArrayList<String> getLenguajes() {
        return lenguajes;
    }

    public void setLenguajes(ArrayList<String> lenguajes) {
        this.lenguajes = lenguajes;
    }

    @Override
    protected String getInfoEspecifica(){
        return "Programador lenguajes= " + lenguajes.toString();
    }

    @Override
    public String toString() {
        return "Programador Lenguajes= " + lenguajes.toString() + ", " + super.toString();
    }
}
