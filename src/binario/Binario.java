
package binario;

import java.io.IOException;
import java.util.Scanner;


public class Binario {

    
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        EmpleadaoManager manager = new EmpleadaoManager();
        int opcion=0;
        
        do{
        System.out.println("********* MENU PRINCIPAL ************");
        System.out.println("1- Agregar Empleado");
        System.out.println("2- Listar Empleado NO despedido");
        System.out.println("3- Agregar venta a empleado");
        System.out.println("4- Pagar empleado");
        System.out.println("5- Despedi Empledao");
        System.out.println("6- Salir");
        System.out.println("Ingrese una opcion");
        opcion= entrada.nextInt();
        
        try{
        switch  (opcion){
            case 1:
             System.out.println("Nombre del empleado:");
                        String nombre = entrada.next();
                        System.out.println("Salario:");
                        double salario = entrada.nextDouble();
                        manager.contratarEmpleado(nombre, salario);
                            
            break;
            
            case 2:
                manager.listarEmpleados();
               
            break;
            
            case 3:
                System.out.println("Codigo del empleado:");
                        int codVenta = entrada.nextInt();
                        System.out.println("Mes (1-12):");
                        int mes = entrada.nextInt();
                        System.out.println("Monto de venta:");
                        double monto = entrada.nextDouble();
                        manager.agregarVenta(codVenta, mes, monto);
            break;
            
            case 4:
                System.out.println("Codigo del empleado:");
                int codPago = entrada.nextInt();
                 manager.payEmployee(codPago); 
            break;
            
            case 5:
                 System.out.println("Codigo del empleado:");
                 int codDespedir = entrada.nextInt();
                 manager.despedirEmpleado(codDespedir);
            break;
            
            
            case 6:
                System.out.println("Adios");
            break;
            
            
            default:
                System.out.println("ERROR");
            break;
        }
            
        
        
                
        } catch (IOException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
        } while (opcion != 6);
    }
    
}
