/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajandoconmapas;

/**
 *
 * @author joelc
 */

import java.util.HashMap;
public class TrabajandoconMapas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("====TRABAJANDO CON MAPAS EN JAVA====");
        System.out.println("1.Se crea el HashMap con información personal...");
        
        //SE CREA LOS DATOS DEL HASHMAP
        
       HashMap<String, Object> informacionPersonal = new HashMap<>();
       informacionPersonal.put("Nombre","Christian Joel Pintag Naula ");
              informacionPersonal.put("Edad","23 años");
                     informacionPersonal.put("Ciudad","Naranjito");
                    
        System.out.println("HashMap inicial: " + informacionPersonal);
        System.out.println("----------------------------------------------------------------------");
        // Se usa un separador para tener una visualización más limpia de la información.
        
        //ACCEDER Y MODIFICAR VALORES   
         System.out.println("2. Accediendo y modificando valores...");
         // Accedemos al valor de "Ciudad Actual"
         String ciudadActual = (String) informacionPersonal.get("Ciudad");
         System.out.println("Ciudad Actual = "+ ciudadActual );
         //Cambiamos la información
         informacionPersonal.put("Ciudad","Milagro");
         System.out.println("Nueva Ciudad = "+ informacionPersonal.get("Ciudad"));
         //Agregamos la profesión
         informacionPersonal.put("Profesión","Estudiante universitario");
         System.out.println("Se agregó una profesión : " + informacionPersonal.get("Profesión"));
         
         System.out.println("----------------------------------------------------------------------");
         // Verificar la existencia de claves
         System.out.println("3.Verificamos si existe la clave de ''Teléfono''");
         
         if(informacionPersonal.containsKey("Teléfono")){
             System.out.println("La clave 'teléfono' YA EXISTE");
        } else {System.out.println("La clave 'teléfono' NO EXISTE; SE LA AGREGARA");
         informacionPersonal.putIfAbsent("Teléfono","0909090909");
         System.out.println("Teléfono agregado: " + informacionPersonal.get("Teléfono"));}
         
         System.out.println("----------------------------------------------------------------------");
         
         //SE ELIMINA LA CLAVE EDAD 
         System.out.println("4. Eliminación clave edad");
         if (informacionPersonal.containsKey("Edad")){
         Object edadEliminada= informacionPersonal.remove("Edad");
         System.out.println("Se eliminó la edad : " + edadEliminada);
         } else {
         System.out.println("La clave 'Edad' no existe ");
         }
         
          System.out.println("----------------------------------------------------------------------");
          //SE IMPRIME EL RESULTADO FINAL
          System.out.println("5. Resultado Final");
          System.out.println("===================");
          System.out.println("Contenido Completado");
          System.out.println(informacionPersonal);
            
          System.out.println("Se presentan los datos de uno en uno ");
          for (String clave : informacionPersonal.keySet()){
    Object valor = informacionPersonal.get(clave);
    System.out.println("*** " + clave + " = " + valor);  
}
                 
    }
    
}
