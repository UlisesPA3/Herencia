public class Empleado {

    private String nombre;
    private int numEmpleado;
    private String categoria;
    private String rfc;

    public Empleado() {
    }

    public Empleado(String categoria, String nombre, int numEmpleado, String rfc) {
        this.categoria = categoria;
        this.nombre = nombre;
        this.numEmpleado = numEmpleado;
        this.rfc = rfc;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumEmpleado() {
        return numEmpleado;
    }

    public void setNumEmpleado(int numEmpleado) {
        this.numEmpleado = numEmpleado;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public double calcularSalario(int diasTrabajados, double costoPorDia){
        return diasTrabajados * costoPorDia;
    }

    public double calcularBono(){
        return 1200.0;
    }

    public double calcularTotalPercepciones(double salario, double bono){
        return salario + bono;
    }

    public double calcularIMSS(double totalPercepciones){
        return totalPercepciones * 0.09;
    }

    public double calcularISR(double totalPercpeciones){
        if(totalPercpeciones <= 4200){
            return totalPercpeciones * 0.05;
        }else if(totalPercpeciones <= 8600){
            return totalPercpeciones * 0.10;
        } else if (totalPercpeciones <= 15000) {
            return totalPercpeciones * 0.15;
        } else if (totalPercpeciones <= 30000) {
            return totalPercpeciones * 0.20;
        } else {
            return totalPercpeciones * 0.30;
        }
    }

    public double calcularTotalDeducciones(double imss, double isr){
        return imss + isr;
    }

    public double calcularSueldoFinal(double totalPercepciones, double totalDeducciones){
        return totalPercepciones - totalDeducciones;
    }

    protected String getInfoEspecifica(){
        return "";
    }

    public String generarRecibo(int diasTrabajados, double costoPorDia){
        double salario = calcularSalario(diasTrabajados, costoPorDia);
        double bono = calcularBono();
        double totalPercepciones = calcularTotalPercepciones(salario, bono);
        double imss = calcularIMSS(totalPercepciones);
        double isr = calcularISR(totalPercepciones);
        double totalDeducciones = calcularTotalDeducciones(imss, isr);
        double sueldoFinal = calcularSueldoFinal(totalPercepciones, totalDeducciones);

        StringBuilder recibo = new StringBuilder();

        String infoEspecifica = getInfoEspecifica();
        if(!infoEspecifica.isEmpty()){
            recibo.append(infoEspecifica).append(", ");
        }

        recibo.append("Empleado (Nombre: ").append(nombre)
                .append(", Numero de Empleado: ").append(numEmpleado)
                .append(", Categoria: ").append(categoria)
                .append(", RFC=").append(rfc).append(")").append("\n");
        recibo.append("PERCEPCIONES\t\t\tDEDEUCCIONES\n");
        recibo.append("Salario : ").append(salario).append("\t\tISR: ").append(isr).append("\n");
        recibo.append("BONO : ").append(bono).append("\t\t\tIMSS: ").append(imss).append("\n");
        recibo.append("Total : ").append(totalPercepciones).append("\t\t\tTotal: ").append(totalDeducciones).append("\n");
        recibo.append("Sueldo a recibir: ").append(sueldoFinal);

        return recibo.toString();
    }

    @Override
    public String toString() {
        return "Empleado (Nombre: " + nombre + ", Número de Empleado: " + numEmpleado +
                ", Categoría: " + categoria + ", RFC=" + rfc + ")";
    }
}
