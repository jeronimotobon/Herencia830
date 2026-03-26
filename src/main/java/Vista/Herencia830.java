/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

/**
 *
 * @author jeron
 */
import modelo.Empleado;
import modelo.Gerente;
import controlador.NominaController;
public class Herencia830 {

    public static void main(String[] args) {
        System.out.println("aprendiendo herencia");
        NominaController control = new NominaController();
        //polimorfismo
        
        
        control.registrarEmpleados(new Empleado("jeronimo tobon",1000));
        control.registrarEmpleados(new Gerente("Jeronimo tobon 2",5000,500));
        
        //lista de pagos 
        System.out.println("==lista de pagos ==");
        for(Empleado emp : control.obtenerLista()){
        //aqui es donde actua el polisformismo : cada objeto sabe como calcular su pago.
        System.out.println("nombre: "+ emp.getNombre());
        System.out.println("pago: $"+  emp.calcularPago());
        System.out.println("---------------------------------");
        
        //sobrecarga
        
        System.out.println("=prueba de sobrecarga");
        Empleado busqueda1 = control. buscar("jeronimo tobon");
        Empleado busqueda2 = control. buscar(1);
        
        System.out.println("=prueba de sobrecarga busqeda por nombre : "+ (busqueda1 != null? busqueda1.getNombre():"no existe"));
        System.out.println("=prueba de sobrecarga busqeda por indice : "+ (busqueda2 != null? busqueda1.getNombre():"no existe"));

        }
    }
}
