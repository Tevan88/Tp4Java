/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp4poo;

/**
 *
 * @author Esteban
 */
public class GestionEmpleados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado empl1 = new Empleado(204, "Esteban", "Programador", 15300);
        System.out.println(Empleado.mostrarTotalEmpleados());
        Empleado empl2 = new Empleado("Ivan", "Jefe de jefes");
        System.out.println(Empleado.mostrarTotalEmpleados());
        Empleado empl3 = new Empleado(100, "Juan", "Gerente", 20500.45);
        System.out.println(Empleado.mostrarTotalEmpleados());
        Empleado empl4 = new Empleado("Lisa", "Junior");
        System.out.println(Empleado.mostrarTotalEmpleados());
        Empleado empl5 = new Empleado(12, "Homero", "Jefe de seguridad", 10000);
        System.out.println(Empleado.mostrarTotalEmpleados());
        
        System.out.println(empl1);
        System.out.println(empl2);
        System.out.println(empl3);
        System.out.println(empl4);
        System.out.println(empl5);
    
        empl1.aumentoSalario(12.5);
        empl4.aumentoSalario(5000);
        empl3.aumentoSalario(10);
        
        System.out.println("");
        System.out.println(empl1);
        System.out.println(empl4);
        System.out.println(empl3);
        
        System.out.println(Empleado.mostrarTotalEmpleados());
        
        
        
    }
    
}
