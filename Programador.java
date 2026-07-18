public class Programador extends Empleado{
private String lenguaje;
public Programador(String n,int e,double s,String l){super(n,e,s);lenguaje=l;}
@Override public void mostrarDatos(){super.mostrarDatos();System.out.println("Lenguaje de programación: "+lenguaje);}
public void programar(){System.out.println(nombre+" desarrolla aplicaciones utilizando "+lenguaje+".");}
}