/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4poo;

/**
 *
 * @author Esteban
 */
public class Empleado {

    private int id;  //Identificador único del empleado.
    private String nombre;   //Nombre completo.
    private String puesto;   //Cargo que desempeña.
    private double salario;   //Salario actual.
    static int totalEmpleados = 0;   //Contador global de empleados creados.
    
    //CONSTRUCTORES
    //Uno que reciba todos los atributos como parámetros
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    
    //Otro que reciba solo nombre y puesto, asignando un id
    //automático y un salario por defecto
     public Empleado(String nombre, String puesto) {
         this.id = totalEmpleados + 1; //id automático
         this.nombre = nombre;
         this.puesto = puesto;
         this.salario = 10000; //Salario por defecto
         totalEmpleados++;
     }
     
     //METODOS SOBRECARGADOS SALARIOS
     //Uno que reciba un porcentaje de aumento.
     
     public void aumentoSalario(double porcentaje) {
         if (porcentaje > 0) {
             this.salario += this.salario * (porcentaje / 100);
         }
     }
      
    //Otro que reciba una cantidad fija a aumentar.
     
     public void aumentoSalario(int cantFija) {
         if(cantFija > 0){
             this.salario += cantFija;
         }
     }
     
     //Método para mostrar empleados creados.
     public static int mostrarTotalEmpleados(){
         return totalEmpleados;
     }
     
     //Método toString.
    @Override
     public String toString() {
         return "Empleado{" + "ID empleado = " + id + ", nombre= " + nombre + ", puesto= " + puesto + ", salario= " 
                 +  salario + ", id_Empleado= " + id + "}";                  
     }

     //Getters

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }
     
     //Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    
}
