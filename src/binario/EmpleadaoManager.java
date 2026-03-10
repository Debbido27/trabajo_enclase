
package binario;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import static java.lang.StackWalker.getInstance;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;


public class EmpleadaoManager {
/*
        Formato del archivo empleado
        1-File codigos.emp
        2-int code=4 bytes mantener mantener 4 bytes
        
    2=File emplpeados emp
    int code
    
    String name
    double salario
    long fechaHired 
    long fechaFired
    
    
        
    
    */
    
    private RandomAccessFile rcods, remps;
    
    public EmpleadaoManager(){
        
     try{   
     File mf = new File("company");
     mf.mkdir();
     
     rcods= new RandomAccessFile("company/codigos.emp","rw");
     remps = new RandomAccessFile("company/empleados.emp","rw");
     initCode();
     }catch(IOException e){
         System.out.println("ERRO");
     }
     
    }
    
private void initCode() throws IOException {
    try {
        if (rcods.length() == 0) {
            rcods.writeInt(1);
        }
    } catch (IOException e) {
        System.out.println("ERROR al inicializar el código");
    }

}
    
    private int getCode(){
    int code = 0;
    try {
        rcods.seek(0);           // mover puntero al inicio
        code = rcods.readInt();  // leer el código actual
        rcods.seek(0);           // volver al inicio
        rcods.writeInt(code + 1); // actualizar al siguiente código
    } catch (IOException e) {
        System.out.println("ERROR al obtener código");
    }
    return code; // devuelve el código actual para usarlo
}
    
    
    public void contratarEmpleado(String name, double salary) throws IOException{
    
     int code = getCode();
    remps.seek(remps.length());
    remps.writeInt(code);
    remps.writeUTF(name);
    remps.writeDouble(salary);
    remps.writeLong(Calendar.getInstance().getTimeInMillis());
    remps.writeLong(0);
    
}

    
  private String employeeFolder(int code){
   return "company/empleado"+code; 
  
  }
  
  
  private RandomAccessFile salesFileFor(int code)throws IOException{
      String dirPadre = employeeFolder(code);
      int year = Calendar.getInstance().get(Calendar.YEAR);      
      String direccion = "ventas"+year+"mp";
      File dir = new File(dirPadre,direccion);
      
      return new RandomAccessFile(dir,"rw");
      
  }
  
  
 
  
  private void createPlayer(int code) throws IOException{
      
      RandomAccessFile ventas = salesFileFor(code);
      
      if(ventas.length()==0);
      for (int i = 0; i < 12; i++) {
         ventas.writeDouble(0.0);
         ventas.writeBoolean(false);
      }
  }
  
  private void CrearEmploye(int code) throws IOException{
      File dir = new File(employeeFolder(code));
      dir.mkdir();
      salesFileFor(code);
      
  }
  
  public void emplyeeList(int search) throws IOException{
      remps.seek(0);
        while (remps.getFilePointer() < remps.length()) {
        int code = remps.readInt();
        String name = remps.readUTF();
        double salario = remps.readDouble();
        Date fechaHired = new Date(remps.readLong());
        Long fired = remps.readLong();
        
        if(code==search){
             System.out.println("Código: " + code);
        System.out.println("Nombre: " + name);
        System.out.println("Salario: " + salario);
        System.out.println("Fecha Contratación: " + fechaHired);
        System.out.println("------------------------");
        if(fired ==0){
             System.out.println("activo");
        }else{
            System.out.println("INACTVIo");
        }
        }
        
        

//eliminar empleado
    }
        
  }
  
  
  private void eliminar(int search) throws IOException{
      remps.seek(0);
      
      while(remps.getFilePointer()<remps.length()){
          long inicio = remps.getFilePointer();
          int code = remps.readInt();
          String name = remps.readUTF();
          double salario = remps.readDouble();
          long fechaFired = remps.readLong();
          
          if(code == search){
              if(fechaFired!=0){
                  System.out.println("DESPEDIDO YA");
                 return;
              }
              
              remps.seek(inicio);
              remps.readInt();
              remps.readUTF();
              remps.readDouble();
              remps.readLong();
              
              remps.writeLong(Calendar.getInstance().getTimeInMillis());
              System.out.println("Despedido");
              return;
          }
      }
  }
  
  
  public void agregarVenta(int code, int mes, double monto) throws IOException{
      RandomAccessFile ventas = salesFileFor(code);
      long pos = (mes -1)*9;
      
      ventas.seek(pos);
      
      double ventaa= ventas.readDouble();
      boolean pagado = ventas.readBoolean();
      ventaa +=monto;
      ventas.seek(pos);
      ventas.writeDouble(ventaa);
      ventas.writeBoolean(false);
      System.out.println("Agregada");
  }
  
  public void verventa (int code) throws IOException{
      RandomAccessFile ventas=salesFileFor(code);
      ventas.seek(0);
      for (int i = 0; i <= 12; i++) {
          double ventass =  ventas.readDouble();
          boolean pagado = ventas.readBoolean();
          
          System.out.println("Mes"+i+"ventas"+ventass+"pagado"+pagado);
      }
  }
  
  public void totalventas(int code) throws IOException{
      RandomAccessFile ventas = salesFileFor(code);
      ventas.seek(0);
      
      double total =0;
      
      for (int i = 0; i < 12; i++) {
          double ventass = ventas.readDouble();
          ventas.readBoolean();
          
          total+=ventass;
      }
      System.out.println("Total Ventas del ano"+total);
      
  }
  
  public void pagarEmpleado(int code, int mes) throws IOException{
      RandomAccessFile ventas = salesFileFor(code);
      long pocision = (mes-1)*9;
      
      ventas.seek(pocision);
      
      double venta = ventas.readDouble();
      
      boolean pagado = ventas.readBoolean();
      
      if(pagado){
          System.out.println("ya se pago");
          return;
      }
      
      double comision = venta*0.10;
      
      System.out.println("VENTA DEL MES "+venta);
      System.out.println("Comision"+comision);
      
      ventas.seek(pocision+8);
      ventas.writeBoolean(true);
  }



  public void despedirEmpleado(int search) throws IOException{
      remps.seek(0);
      while(remps.getFilePointer()<remps.length()){
          long inicio = remps.getFilePointer();
          int code = remps.readInt();
          String name = remps.readUTF();
          double sal = remps.readDouble();
          long hired = remps.readLong();
          long fired = remps.readLong();
          
          if(code == search){
              if(fired!=0){
                  System.out.println("El empleado ya fue despedido");
                  return;
              }
              
              remps.seek(remps.getFilePointer()-8);
              remps.writeLong(Calendar.getInstance().getTimeInMillis());
              System.out.println("Empleado '"+name+"' despedido");
              return;
          }
      }
      
      System.out.println("Empleado no encontrado");
  }
  
   private RandomAccessFile billsFileFor(int code)throws IOException{
       String dirPadre = employeeFolder(code);
       File dir = new File(dirPadre, "recibos.emp");
       return new RandomAccessFile(dir,"rw");
   }
 
  
   public boolean isEmployeePayed(int code) throws IOException{
       RandomAccessFile ventas = salesFileFor(code);
       int mes = Calendar.getInstance().get(Calendar.MONTH)+1;
       long pos = (long)(mes -1)*9;
       
       ventas.seek(pos);
       ventas.readDouble();
       boolean pagado = ventas.readBoolean();
       return pagado;
   }
   
   public void payEmployee(int code) throws IOException{
       remps.seek(0);
       String nombre = null;
       double salarioBase=0;
       boolean encontrado = false;
       
       while(remps.getFilePointer()<remps.length()){
           int c = remps.readInt();
           String name = remps.readUTF();
           double sal = remps.readDouble();
           long hired = remps.readLong();
           long fired = remps.readLong();
           
           if(c == code){
               if(fired !=0){
                   System.out.println("No se pudo pagar");
                   return;
               }
               
               nombre = name;
               salarioBase = sal;
               encontrado = true;
               break;
               
           }
           
           
       }
       
       if(!encontrado){
           System.out.println("No se pudo pagar");
           return;
       }
       
       if(isEmployeePayed(code)){
           System.out.println("No se pudo pagar");
           return;
       }
       
       int anio = Calendar.getInstance().get(Calendar.YEAR);
       int mes = Calendar.getInstance().get(Calendar.MONTH);
       
       RandomAccessFile ventas = salesFileFor(code);
       long pos = (long)(mes-1)*9;
       ventas.seek(pos);
       double totalVentas = ventas.readDouble();
       
       double sueldo = salarioBase+(totalVentas*0.10);
       double deduccion = sueldo *0.035;
       double total = sueldo-deduccion;
       
       RandomAccessFile bills = billsFileFor(code);
       bills.seek(bills.length());
       bills.writeLong(Calendar.getInstance().getTimeInMillis());
       bills.writeDouble(sueldo);
       bills.writeDouble(deduccion);
       bills.writeDouble(anio);
       bills.writeInt(mes);
       
       ventas.seek(pos+8);
       ventas.writeBoolean(true);
       
       System.out.println("Empleado "+nombre+"Se le pago los LPS"+total);
       
   }
   
   public void printEmployee(int code) throws IOException{
       remps.seek(0);
       boolean encontrado = false;
       String nombre = null;
       double salario =0;
       Date fechaContratacion = null;
       
       while(remps.getFilePointer()<remps.length()){
           int c       = remps.readInt();
        String name = remps.readUTF();
        double sal  = remps.readDouble();
        long hired  = remps.readLong();
        long fired  = remps.readLong();

        if (c == code) {
            nombre           = name;
            salario          = sal;
            fechaContratacion = new Date(hired);
            encontrado       = true;
            break;
        }
       }
       
       if(!encontrado){
           System.out.println("Empleado no encontrado");
           return;
       }
       
      
    System.out.println("Codigo: " + code + " Nombre: " + nombre +
                       " Salario: " + salario +
                       " Fecha de contratacion: " + fechaContratacion); 
       
    
       RandomAccessFile ventas = salesFileFor(code);
       ventas.seek(0);
    double totalAnual = 0;

    for (int i = 1; i <= 12; i++) {
        double monto = ventas.readDouble();
        ventas.readBoolean();
        totalAnual += monto;
        System.out.println("Mes " + i + " : " + monto);
    }
    
       System.out.println("Total ventas del anio"+totalAnual);
       
       RandomAccessFile bills = billsFileFor(code);
       bills.seek(0);
       
       int contadorRecibos=0;
       
      while (bills.getFilePointer() < bills.length()) {
        bills.skipBytes(32);
        contadorRecibos++;
    }
      
       System.out.println("Total pagos realizados"+contadorRecibos);
   }
  
  
  
   
}
