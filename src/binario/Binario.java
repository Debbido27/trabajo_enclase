
package binario;

import java.util.Scanner;


public class Binario {

    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        EmpleadoManager manager = new EmpleadoManager();
        int opcion=0;
        
        System.out.println("********* MENU PRINCIPAL ************");
        System.out.println("1- Agregar Empleado");
        System.out.println("2- Listar Empleado NO despedido");
        System.out.println("3- Agregar venta a empleado");
        System.out.println("4- Pagar empleado");
        System.out.println("5- Despedi Empledao");
        System.out.println("6- Salir");
        System.out.println("Ingrese una opcion");
        opcion= entrada.nextInt();
        
        switch  (opcion){
            case 1:
             System.out.println("Nombre del empleado:");
                        String nombre = entrada.next();
                        System.out.println("Salario:");
                        double salario = entrada.nextDouble();
                        manager.contratarEmpleado(nombre, salario);
                        break;     
            break;
            
            case 2:
            break;
            
            case 3:
            break;
            
            case 4:
            break;
            
            case 5:
            break;
            
            
            case 6:
            break;
            
            
            default:
            break;
        }
            
        
        
        
    }
    
}
