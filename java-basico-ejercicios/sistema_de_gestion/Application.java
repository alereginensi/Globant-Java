package sistema_de_gestion;

import java.util.*;

import sistema_de_gestion.modelos.Empleado;


public class Application {
    public static void main(String[] args) {
        int op;
        Scanner sc= new Scanner(System.in);
        Empleado empleado =new Empleado();
        ArrayList<Empleado> listaEmpleados=new ArrayList<>();
        String dato="";
        System.out.println("Ingese una opcion 1.Filtrar por nombre 2.Filtrar por depto.");
         
        do {
            op=sc.nextInt();
            switch (op) {
                case 1:            
                empleado.filtrarEmpleados("nombre",listaEmpleados,dato);
                    break;
                case 2:
               empleado.filtrarEmpleados("departamento",listaEmpleados, dato);
                break;       
            }
            
        } while (op!=0);
        sc.close();
    }
}
