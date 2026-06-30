
package crudalumnos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;


public class Archivo {
    
    public static <T> boolean guardar(T dato, String path, boolean agregar){
        
        try{
            FileWriter escritor = new FileWriter(path, agregar);
            escritor.write(dato.toString());
            escritor.write("\n");
            escritor.close();
            //System.out.println("Alumno agregado");
            return true;
            
        }catch(Exception e){
            System.out.println("ERROR ARCHIVO: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean buscarAlumno(int legajo, String path){
        String[] cadena;
        String legajoTmp;
        Integer legajoBuscado;
        try{
            FileReader archivo = new FileReader(path);
            BufferedReader lector = new BufferedReader(archivo);
            
            String linea;
            
            while((linea = lector.readLine()) != null){
                if(linea.isEmpty()){
                    continue;
                }
                cadena = linea.split("-");
                legajoTmp = cadena[0].trim();
                
                legajoBuscado = Integer.parseInt(legajoTmp);
                if(legajoBuscado == legajo){
                    return true;
                }
            }
            lector.close();
            archivo.close();
            return false;
        }catch(Exception e){
            System.out.println("ERROR EN BUSCAR: " + e.getMessage());
            return false;
        }
    }
    
    public static String leer(String path){
        StringBuilder sb = new StringBuilder();
        try{
            FileReader archivo = new FileReader(path);
            BufferedReader lector = new BufferedReader(archivo);
            String linea;
            
            while((linea = lector.readLine()) != null){
                sb.append(linea).append("\n");
            }
            lector.close();
            archivo.close();
            return sb.toString();
            
        }catch(Exception e){
            return "ERROR en LEER: " + e.getMessage();
        }
    }
    
    public static boolean eliminarAlumno(Alumno alumno, String path){
        StringBuilder alumnosTMP = new StringBuilder();
        int legajoBuscado = alumno.getLegajo();
        String[] atributos;
        String legaTMP;
        
        if(buscarAlumno(legajoBuscado, path)){
            try{
               // System.out.println("Entrando al try");
                FileReader archivoLeer = new FileReader(path);
                BufferedReader lector = new BufferedReader(archivoLeer);
                
                String linea;
                //System.out.println("Antes de while");
                while((linea = lector.readLine()) != null){
                    if(linea.isEmpty()){
                        continue;
                    }
                    atributos = linea.split("-");
                    legaTMP = atributos[0].trim();
                    
                    if(legajoBuscado != Integer.parseInt(legaTMP)){
                  //      System.out.println("Coindicendia");
                        alumnosTMP.append(linea).append("\n");
                    } 
                }
                lector.close();
                archivoLeer.close();
                //System.out.println("Antes de guardar");
                guardar(alumnosTMP.toString(), path, false);
                
                //System.out.println("Antes retorno");
                return true;
                
            }catch(Exception e){
                System.out.println("ERROR en BORRAR: " + e.getMessage());
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }
    
    public static boolean modificarAlumno(Alumno alumno, String path){
        StringBuilder alumnosTMP = new StringBuilder();
        int legajoBuscado = alumno.getLegajo();
        String[] atributos;
        String legaTMP;
        
        if(buscarAlumno(legajoBuscado, path)){
            try{
                FileReader archivoLeer = new FileReader(path);
                BufferedReader lector = new BufferedReader(archivoLeer);
                
                String linea;
                
                while((linea = lector.readLine()) != null){
                    atributos = linea.split("-");
                    legaTMP = atributos[0].trim();
                    
                    if(legajoBuscado != Integer.parseInt(legaTMP)){
                        //guardar(linea, path, true);
                        alumnosTMP.append(linea).append("\n");
                    } 
                    else{
                        alumnosTMP.append(alumno.toString()).append("\n");
                    }
                    
                }
                lector.close();
                archivoLeer.close();
                
                guardar(alumnosTMP.toString(), path, false);
                
                return true;
                
            }catch(Exception e){
                System.out.println("ERROR en MODIFICAR: " + e.getMessage());
                return false;
            }
        }
        return false;
    }
}
