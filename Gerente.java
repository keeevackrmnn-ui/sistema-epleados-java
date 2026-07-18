public class Gerente extends Empleado{
private String departamento;
public Gerente(String n,int e,double s,String d){super(n,e,s);departamento=d;}
@Override public void mostrarDatos(){super.mostrarDatos();System.out.println("Departamento: "+departamento);}
public void dirigirProyecto(){System.out.println(nombre+" dirige el departamento de "+departamento+".");}
}