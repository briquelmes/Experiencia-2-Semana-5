package sistema_teatro_moro_s5;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Benjamin Riquelme
 */
public class Sistema_Teatro_Moro_S5 {
   
    static ArrayList<TeatroMoroObra> obras = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Creacion de obras para funcionamiento del sistema
        TeatroMoroObra obra = new TeatroMoroObra("Hamlet", 30, 30000, 20000, 10000);
        TeatroMoroObra obra2 = new TeatroMoroObra("Romeo y Julieta", 30, 25000, 15000, 8000);
        obras.add(obra);
        obras.add(obra2);
        
        int cantidadEntradas;
        String ubicacionEntrada;
        int subtotalVenta = 0;
        double descuentoAplicado = 0.0;
        double descuentoPromo = 0.0;
        int totalAPagar;
        int precioUnitario = 0;
        
        int opcion;
        boolean salir = false;
        
        System.out.println("=== Bienvenido al sistema de ventas del "+ TeatroMoroObra.NOMBRE_TEATRO + " ===");
        
        while(!salir) {
            System.out.println("\n--- Menu de Opciones ---");
            System.out.println("1. Venta de Entradas");
            System.out.println("2. Mostrar promociones");
            System.out.println("3. Buscar entrada");
            System.out.println("4. Eliminar entrada");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine(); // Consumir salto de línea
                switch (opcion) {
                    case 1: // Venta de entradas
                        TeatroMoroObra obraSeleccionada = pedirObra(sc);
                        cantidadEntradas = pedirCantidadEntradas(sc);
                        ubicacionEntrada = pedirUbicacion(sc,obraSeleccionada);
                        
                        if(ubicacionEntrada.equalsIgnoreCase("VIP")) {
                            subtotalVenta = cantidadEntradas * obraSeleccionada.getPrecioVIP();
                            precioUnitario = obraSeleccionada.getPrecioVIP();
                        } else if(ubicacionEntrada.equalsIgnoreCase("Platea")) {
                            subtotalVenta = cantidadEntradas * obraSeleccionada.getPrecioPlatea();
                            precioUnitario = obraSeleccionada.getPrecioPlatea();
                        } else if(ubicacionEntrada.equalsIgnoreCase("General")) {
                            subtotalVenta = cantidadEntradas * obraSeleccionada.getPrecioGeneral();
                            precioUnitario = obraSeleccionada.getPrecioGeneral();
                        }
                        
                        if(esEstudiante(sc)) {
                            descuentoAplicado = subtotalVenta * 0.10; // 10% de descuento para estudiante
                            obraSeleccionada.venderEntradas(cantidadEntradas,"Estudiante", ubicacionEntrada.toUpperCase());
                        } else if(esTerceraEdad(sc)) {
                            descuentoAplicado = subtotalVenta * 0.15; // 15% de descuento para tercera edad
                            obraSeleccionada.venderEntradas(cantidadEntradas,"Tercera Edad",ubicacionEntrada.toUpperCase()); 
                        } else {
                            obraSeleccionada.venderEntradas(cantidadEntradas,"Normal",ubicacionEntrada.toUpperCase());
                        }
                        
                        totalAPagar = (int) (subtotalVenta - descuentoAplicado);
                        if(cantidadEntradas == 2) { // 30% dcto por la compra de dos entradas (promoción)
                            descuentoPromo = totalAPagar * 0.3;
                            totalAPagar -= descuentoPromo;
                            System.out.println("Se ha aplicado un 30% de descuento por promoción.");
                        } else if(cantidadEntradas == 3) { // 50% dcto por la compra de tres entradas (promoción)
                            descuentoPromo = totalAPagar * 0.5;
                            totalAPagar -= descuentoPromo;
                            System.out.println("Se ha aplicado un 50% de descuento por promoción.");
                        }
                        
                        if(obraSeleccionada.getEntradasDisponibles() >= cantidadEntradas) {
                            obraSeleccionada.actualizarTotalIngresos(totalAPagar); // actualizar ingresos totales del Teatro Moro
                        
                            System.out.println("\n--- Resumen de la compra ---");
                            System.out.println("Teatro: " + TeatroMoroObra.NOMBRE_TEATRO);
                            System.out.println("Obra seleccionada: " + obraSeleccionada.getNombreObra());
                            System.out.println("Cantidad de entradas: " + cantidadEntradas);
                            System.out.println("Precio unitario entrada: $" + precioUnitario);
                            System.out.println("Subtotal: $" + subtotalVenta + " CLP");
                            System.out.println("Descuento aplicado: $" + (subtotalVenta-totalAPagar) + " CLP");
                            System.out.println("Total a pagar: $" + totalAPagar + " CLP");
                            System.out.println("¡Gracias por su compra!");
                        }
                        
                        break;
                    case 2:
                        System.out.println("\nHay disponibilidad de las siguientes promociones: ");
                        System.out.println("- 30% Descuento adicional total por la compra de dos entradas de cualquier tipo");
                        System.out.println("- 50% Descuento adicional total por la compra de tres entradas de cualquier tipo");
                        break;
                    case 3:
                        System.out.println("\nBuscar entrada por:");
                        System.out.println("1. Número (id)");
                        System.out.println("2. Ubicación");
                        System.out.println("3. Tipo (Estudiante, Tercera edad, Normal)");
                        System.out.print("Selecciona una opción: ");
                        int opcionBuscar = 0;
                        opcionBuscar = sc.nextInt();
                        while(opcionBuscar != 1 && opcionBuscar != 2 && opcionBuscar != 3) {
                            System.out.println("Opción inválida. Por favor, ingrese una opción nuevamente: ");
                            opcionBuscar = sc.nextInt();
                        }
                        if(opcionBuscar == 1) {
                            pedirId(sc); // buscar Entrada por ID
                        } else if(opcionBuscar == 2) {
                            pedirBuscarUbicacion(sc); // buscar entrada por ubicación
                        } else if(opcionBuscar == 3) {
                            pedirBuscarTipo(sc); // buscar entrada por tipo
                        }
                        break;
                    case 4:
                        System.out.println("Ingrese el número (id) de la entrada a eliminar: ");
                        int opcionEliminar = sc.nextInt();
                        Entrada e = buscarId(opcionEliminar);
                        if(e == null) {
                            System.out.println("No se encontró la entrada a eliminar.");
                        } else {
                            for(TeatroMoroObra o : obras) {
                                o.eliminarEntrada(e);
                            }  
                        }
                        break;
                    case 5:
                        System.out.println("Salida con exito.");
                        salir = true;
                        break;
                    default:
                        System.out.println("Opcion no valida. Por favor, intente de nuevo.");;
                }
            } else {
                System.out.println("Entrada invalida. Por favor, intente de nuevo.");
                sc.nextLine(); // Consumir entrada invalida
            }
            // Reseteo de variables para futuras compras
            cantidadEntradas = 0;
            ubicacionEntrada = "";
            subtotalVenta = 0;
            descuentoAplicado = 0.0;
            descuentoPromo = 0.0;
            totalAPagar = 0;
            precioUnitario = 0;
        }
        
        
        
    }

    public static void pedirBuscarTipo(Scanner sc) {
        System.out.println("\nIngrese Tipo: ");
        System.out.println("1. Estudiante");
        System.out.println("2. Tercera Edad");
        System.out.println("3. Normal");
        int opcionTipo = sc.nextInt();
        
        while(opcionTipo != 1 && opcionTipo != 2 && opcionTipo != 3) {
            System.out.println("Opción inválida. Por favor, ingrese una opción nuevamente: ");
            opcionTipo = sc.nextInt();
        }
        if(opcionTipo == 1) {
            System.out.println("\nEntradas Estudiante:");
            for(TeatroMoroObra o : obras) {
                o.mostrarEntradasEstudiante();
            }
        } else if(opcionTipo == 2) {
            System.out.println("\nEntradas Tercera Edad:");
            for(TeatroMoroObra o : obras) {
                o.mostrarEntradasTerceraEdad();
            }
        } else if(opcionTipo == 3) {
            System.out.println("\nEntradas Normal:");
            for(TeatroMoroObra o : obras) {
                o.mostrarEntradasNormal();
            }
        }
    }
    
    public static void pedirBuscarUbicacion(Scanner sc) {
        System.out.println("\nIngrese ubicación: ");
        System.out.println("1. VIP");
        System.out.println("2. Platea");
        System.out.println("3. General");
        int opcionUbicacion = sc.nextInt();
        
        while(opcionUbicacion != 1 && opcionUbicacion != 2 && opcionUbicacion != 3) {
            System.out.println("Opción inválida. Por favor, ingrese una opción nuevamente: ");
            opcionUbicacion = sc.nextInt();
        }
        if(opcionUbicacion == 1) {
            System.out.println("\nEntradas VIP:");
            for(TeatroMoroObra o : obras) {
                o.mostrarEntradasVIP();
            }
        } else if(opcionUbicacion == 2) {
            System.out.println("\nEntradas Platea:");
            for(TeatroMoroObra o : obras) {
                o.mostrarEntradasPlatea();
            }
        } else if(opcionUbicacion == 3) {
            System.out.println("\nEntradas General:");
            for(TeatroMoroObra o : obras) {
                o.mostrarEntradasGeneral();
            }
        }
    }
      
    // Pregunta al usuario si es de tercera edad y devuelve true/false
    public static boolean esTerceraEdad(Scanner sc) {
        while (true) {
            System.out.print("¿Es persona de tercera edad? (S/N): ");
            String respuesta = sc.nextLine().trim();

            if (respuesta.equalsIgnoreCase("S")) {
                return true; // es tercera edad
            } else if (respuesta.equalsIgnoreCase("N")) {
                return false; // no es tercera edad
            } else {
                System.out.println("Respuesta inválida. Por favor ingrese 'S' o 'N'.");
            }
        }
    }
    
    // Pregunta al usuario si es estudiante y devuelve true/false
    public static boolean esEstudiante(Scanner sc) {
        while (true) {
            System.out.print("¿Es estudiante? (S/N): ");
            String respuesta = sc.nextLine().trim();

            if (respuesta.equalsIgnoreCase("S")) {
                return true; // es estudiante
            } else if (respuesta.equalsIgnoreCase("N")) {
                return false; // no es estudiante
            } else {
                System.out.println("Respuesta inválida. Por favor ingrese 'S' o 'N'.");
            }
        }
    }
    
    // Busca si existe un ID dado como parámetro en la lista de "entradas". Si existe lo retorna, sino retorna null.
    public static Entrada buscarId(int id) {
        for (TeatroMoroObra obra : obras) {
            Entrada e = obra.buscarId(id);
            if(e != null) {
                return e;
            }
        }
        return null; // no encontrada
    }
    
    // Busca si existe la obra dada como parámetro. Si existe la retorna, sino retorna null.
    public static TeatroMoroObra buscarObra(String nombreObra) {
        for (TeatroMoroObra o : obras) {
            if (o.getNombreObra().equalsIgnoreCase(nombreObra)) {
                return o;
            }
        }
        return null; // no encontrada
    }
    
    // Pide y valida un ID existente
    public static Entrada pedirId(Scanner sc) {
        while (true) {
            System.out.println("Ingrese el ID a buscar: ");
            int id = sc.nextInt();

            Entrada encontrado = buscarId(id);
            if (encontrado != null) {
                System.out.println("ID encontrado: \n"+encontrado.toString());
                return encontrado;
            }
            System.out.println("ID no existente, por favor intente de nuevo.");
        }
    }
    
    // Pide y valida el nombre de una obra existente
    public static TeatroMoroObra pedirObra(Scanner sc) {
        while (true) {
            System.out.println("Ingrese el nombre de la obra: ");
            System.out.println("- Hamlet");
            System.out.println("- Romeo y Julieta");
            String nombre = sc.nextLine();

            TeatroMoroObra encontrada = buscarObra(nombre);
            if (encontrada != null) {
                System.out.println("Obra encontrada, " + encontrada.getEntradasDisponibles() + " entradas disponibles.");
                return encontrada;
            }
            System.out.println("Obra no existente, por favor intente de nuevo.");
        }
    }

    // Pide un número entero positivo
    public static int pedirCantidadEntradas(Scanner sc) {
        while (true) {
            System.out.print("Ingrese la cantidad de entradas a comprar: ");
            String input = sc.nextLine();
            try {
                int cantidad = Integer.parseInt(input);
                if (cantidad > 0) return cantidad;
                System.out.println("La cantidad debe ser un número positivo.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
            }
        }
    }

    // Pide ubicación válida (VIP, Platea o General)
    public static String pedirUbicacion(Scanner sc, TeatroMoroObra obra) {
        while (true) {
            System.out.println("Ingrese ubicación (VIP, Platea o General): ");
            System.out.println("VIP: $"+obra.getPrecioVIP());
            System.out.println("Platea: $"+obra.getPrecioPlatea());
            System.out.println("General: $"+obra.getPrecioGeneral());
            System.out.print("> ");
            String ubicacion = sc.nextLine();
            if (ubicacion.equalsIgnoreCase("VIP") ||
                ubicacion.equalsIgnoreCase("Platea") ||
                ubicacion.equalsIgnoreCase("General")) {
                return ubicacion;
            }
            System.out.println("Ubicacion inválida. Debe ser VIP, Platea o General.");
        }
    }
    
}
