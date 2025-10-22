package a34;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmpleadoCRUD crud = new EmpleadoCRUD();
        int opcion;

        do {
            System.out.println("\n---MENÚ EMPLEADOS SCOTT---");
            System.out.println("1. Listar empleados");
            System.out.println("2. Insertar empleado");
            System.out.println("3. Actualizar salario");
            System.out.println("4. Eliminar empleado");
            System.out.println("5. Buscar empleado por nombre");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    List<Empleado> lista = crud.listar();
                    lista.forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Número de empleado: ");
                    int empno = sc.nextInt();
                    System.out.print("Nombre: ");
                    String nombre = sc.next();
                    System.out.print("Puesto: ");
                    String job = sc.next();
                    System.out.print("Jefe (MGR) o 0 si no tiene: ");
                    int mgr = sc.nextInt();
                    System.out.print("Salario: ");
                    int sal = sc.nextInt();
                    System.out.print("Comisión (0 si no tiene): ");
                    int comm = sc.nextInt();
                    System.out.print("Deptno: ");
                    int deptno = sc.nextInt();
                    Empleado e = new Empleado(empno, nombre, job,
                            (mgr == 0 ? null : mgr),
                            new Date(System.currentTimeMillis()),
                            sal,
                            (comm == 0 ? null : comm),
                            deptno);
                    crud.insertar(e);
                    break;
                case 3:
                    System.out.print("Empno del empleado: ");
                    int id = sc.nextInt();
                    System.out.print("Nuevo salario: ");
                    int nuevoSalario = sc.nextInt();
                    crud.actualizarSalario(id, nuevoSalario);
                    break;
                case 4:
                    System.out.print("Empno del empleado a eliminar: ");
                    int eliminarId = sc.nextInt();
                    crud.eliminar(eliminarId);
                    break;
                case 5:
                    System.out.print("Buscar por nombre: ");
                    String nombreBuscado = sc.next();
                    crud.buscarPorNombre(nombreBuscado);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);

        sc.close();
    }
}

