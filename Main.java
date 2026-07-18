public class Main{
public static void main(String[]args){
Gerente g=new Gerente("Carlos López",45,25000,"Ventas");
Programador p=new Programador("Ana Martínez",28,18000,"Java");
System.out.println("=== GERENTE ===");g.mostrarDatos();g.trabajar();g.dirigirProyecto();
System.out.println();
System.out.println("=== PROGRAMADOR ===");p.mostrarDatos();p.trabajar();p.programar();
}}