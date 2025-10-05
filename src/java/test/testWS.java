package test;

import ws.WSOperaciones;
import ws.WSOperaciones_Service;

public class testWS {

    public static void main(String[] args) {
        // CREAR CLIENTE
        WSOperaciones_Service servicio=new WSOperaciones_Service();
        WSOperaciones cliente = servicio.getWSOperacionesPort();
        
        //Utilizar metodos
        //1.Login
        if (cliente.login("kevin", "kevin12")) {
            System.out.println("CREDENCIALES CORRECTOS");
        }else{
            System.out.println("CREDENCIALES INCORRECTOS");
        }
        //2.metodo pago
        System.out.println(cliente.procesarPago(200, 250));
    }
    
    
    
    
}
