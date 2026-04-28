package org.example.view;

import org.example.dao.ClienteDAO;
import org.example.dao.MascotaDAO;
import org.example.dao.TelefonoDAO;
import org.example.dao.VeterinarioDAO;
import org.example.model.Cliente;
import org.example.model.Mascota;
import org.example.model.Telefono;
import org.example.model.Veterinario;
import org.example.utils.Herramientas;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuCRUD {

    Scanner sc = new Scanner(System.in);
    ClienteDAO clienteDao = new ClienteDAO();
    TelefonoDAO telefonoDao = new TelefonoDAO();
    MascotaDAO mascotaDao = new MascotaDAO();
    VeterinarioDAO veterinarioDao = new VeterinarioDAO();
    Herramientas h = new Herramientas();

    public void menuGestion(){
        int opcion = -1;

        do{
            System.out.println("-----GESTIÓN BASE DE DATOS-----");
            System.out.println("1. Gestionar Clientes.");
            System.out.println("2. Gestionar Mascotas.");
            System.out.println("3. Gestionar Veterinarios.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    menuGestionCliente();
                    break;
                case 2:
                    menuGestionMascotas();
                    break;
                case 3:
                    menuGestionarVeterinarios();
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Gestión de Datos.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuGestionCliente(){
        int opcion = -1;

        do{
            System.out.println("-----GESTIÓN CLIENTES-----");
            System.out.println("1. Ver todos los Clientes.");
            System.out.println("2. Crear nuevo Cliente.");
            System.out.println("3. Modificar Cliente.");
            System.out.println("4. Borrar Cliente.");
            System.out.println("5. Gestionar Teléfonos de Clientes.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    List<Cliente> clientes = clienteDao.consultarClientes();

                    for (Cliente cliente : clientes) {
                        List<Telefono> telefonos = telefonoDao.mostrarTelefonosPorDniCliente(cliente.getDniCliente());
                        String mensaje = cliente.getNombre() + ", DNI: " + cliente.getDniCliente();
                        for (Telefono telefono : telefonos) {
                            if (telefono.getDescripcion() != null) {
                                mensaje += "\n    " + telefono.getNumero() + " - " + telefono.getDescripcion();
                            } else {
                                mensaje += "\n    " + telefono.getNumero() ;
                            }
                        }
                        System.out.println(mensaje);
                    }
                    break;
                case 2:
                    String nombre;
                    do {
                        System.out.println("Introduce el nombre del nuevo cliente:");
                        nombre = sc.nextLine().trim();
                        if (nombre.length() > 100){
                            System.out.println("El nombre no puede tener mas de 100 caracteres.");
                        }
                    } while (nombre.length() > 100);
                    String dni;
                    do {
                        System.out.println("Introduce el DNI de " + nombre + ":");
                        dni = sc.nextLine().trim();
                        if (clienteDao.existeDni(dni)){
                            System.out.println("Ya existe un cliente con DNI " + dni + ".");
                        } else if (dni.length()>9){
                            System.out.println("El dni no puede tener mas de 9 caracteres.");
                        }
                    } while (clienteDao.existeDni(dni) || dni.length() > 9);
                    Cliente nuevoCliente = new Cliente(nombre, dni);
                    clienteDao.insertarCliente(nuevoCliente);
                    break;
                case 3:
                    menuModificarCliente();
                    break;
                case 4:
                    System.out.println("Introduce el DNI del cliente que quieres borrar:");
                    String dniBorrar = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniBorrar)){
                        int idClienteBorrar = clienteDao.buscarClientePorDni(dniBorrar).getIdCliente();
                        clienteDao.eliminarCliente(idClienteBorrar);
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniBorrar + ".");
                    }
                    break;
                case 5:
                    menuGestionarTelefonos();
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Gestión de Clientes.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuModificarCliente(){
        int opcion = -1;

        do{
            System.out.println("-----MODIFICAR CLIENTE-----");
            System.out.println("1. Modificar nombre de Cliente.");
            System.out.println("2. Modificar DNI del Cliente.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    System.out.println("Introduce el DNI del cliente al que quieres cambiar el nombre:");
                    String dniCambiarNombre = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniCambiarNombre)){
                        int idClienteCambiarNombre = clienteDao.buscarClientePorDni(dniCambiarNombre).getIdCliente();
                        String nuevoNombre;
                        do {
                            System.out.println("Introduce el nuevo nombre para el cliente con DNI " + dniCambiarNombre + ".");
                            nuevoNombre = sc.nextLine().trim();
                            if (nuevoNombre.length() > 100){
                                System.out.println("El nombre no puede tener mas de 100 caracteres.");
                            }
                        } while (nuevoNombre.length() > 100);
                        clienteDao.actualizarNombreCliente(idClienteCambiarNombre, nuevoNombre);
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniCambiarNombre + ".");
                    }
                    break;
                case 2:
                    System.out.println("Introduce el DNI actual del cliente al que quieres cambiar el DNI:");
                    String dniCambiarDni = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniCambiarDni)){
                        int idClienteCambiarDni = clienteDao.buscarClientePorDni(dniCambiarDni).getIdCliente();
                        String nombreCliente = clienteDao.buscarClientePorDni(dniCambiarDni).getNombre();
                        String nuevoDni;
                        do {
                            System.out.println("Introduce el nuevo DNI para el cliente " + nombreCliente + ".");
                            nuevoDni = sc.nextLine().trim();
                            if (clienteDao.existeDni(nuevoDni)){
                                System.out.println("Ya existe un cliente con DNI " + nuevoDni + ".");
                            }
                            if (nuevoDni.length() > 9){
                                System.out.println("El dni no puede tener mas de 9 caracteres.");
                            }
                        } while (clienteDao.existeDni(nuevoDni) || nuevoDni.length() > 9);
                        clienteDao.actualizarDniCliente(idClienteCambiarDni, nuevoDni);
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniCambiarDni + ".");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de modificación de Cliente.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuGestionMascotas(){
        int opcion = -1;

        do{
            System.out.println("-----GESTIÓN MASCOTAS-----");
            System.out.println("1. Ver todas las Mascotas.");
            System.out.println("2. Crear nueva Mascota.");
            System.out.println("3. Modificar Mascota.");
            System.out.println("4. Borrar Mascota.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    List<Mascota> mascotas = mascotaDao.consultarMascotas();

                    for (Mascota mascota : mascotas) {
                        String mensaje = mascota.getEspecie() + ": " + mascota.getNombre();
                        if (mascota.getNumeroChip() != null){
                            mensaje += " (" + mascota.getNumeroChip() + ")";
                        }
                        Cliente cliente = clienteDao.buscarClientePorId(mascota.getIdCliente());
                        mensaje += " - Dueño: " + cliente.getNombre() + ", DNI: " + cliente.getDniCliente();
                        System.out.println(mensaje);
                    }
                    break;
                case 2:
                    String nombre;
                    do {
                        System.out.println("Introduce el nombre de la nueva mascota:");
                        nombre = sc.nextLine().trim();
                        if (nombre.length() > 20){
                            System.out.println("El nombre no puede tener mas de 20 caracteres.");
                        }
                    } while (nombre.length() > 20);
                    String dni;
                    do {
                        System.out.println("Introduce el DNI del dueño de " + nombre + ":");
                        dni = sc.nextLine().trim();
                        if (!clienteDao.existeDni(dni)){
                            System.out.println("No existe ningún cliente con DNI " + dni + ".");
                        }
                    } while (!clienteDao.existeDni(dni));
                    int idCliente = clienteDao.buscarClientePorDni(dni).getIdCliente();
                    String especie;
                    do {
                        System.out.println("Introduce la especie de " + nombre + ".");
                        especie = sc.nextLine().trim();
                        if (especie.length() > 50) {
                            System.out.println("La especie no puede tener mas de 50 caracteres.");
                        }
                    } while (especie.length() > 50);
                    String numeroChip = null;
                    String respuesta;
                    do{
                        System.out.println("¿Tiene número de chip? (Si/No)");
                        respuesta = sc.nextLine().trim();
                        if (respuesta.equalsIgnoreCase("no")){
                            numeroChip = null;
                        } else if (respuesta.equalsIgnoreCase("si")) {
                            do {
                                System.out.println("Introduce el número de chip:");
                                numeroChip = sc.nextLine().trim();
                                if (mascotaDao.existeNumeroChip(numeroChip)) {
                                    System.out.println("Ya existe una mascota con el número de chip " + numeroChip + ".");
                                }
                                if (numeroChip.length() > 15) {
                                    System.out.println("El número de chip no puede tener mas de 15 caracteres.");
                                }
                            }while(mascotaDao.existeNumeroChip(numeroChip) || numeroChip.length() > 15);
                        } else {
                            System.out.println("No he entendido la respuesta.");
                        }
                    } while (!respuesta.equalsIgnoreCase("no") && !respuesta.equalsIgnoreCase("si"));
                    Mascota nuevaMascota = new Mascota(idCliente, nombre, especie, numeroChip);
                    mascotaDao.insertarMascota(nuevaMascota);
                    break;
                case 3:
                    menuModificarMascota();
                    break;
                case 4:
                    System.out.println("Introduce el DNI del dueño de la mascota que quieres borrar:");
                    String dniDuenoBorrar = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniDuenoBorrar)){
                        Mascota mascotaABorrar = h.elegirMascota(dniDuenoBorrar);
                        if (mascotaABorrar!=null) {
                            mascotaDao.eliminarMascota(mascotaABorrar.getIdMascota());
                        }
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniDuenoBorrar + ".");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Gestión de Mascotas.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuModificarMascota(){
        int opcion = -1;

        do{
            System.out.println("-----MODIFICAR MASCOTA-----");
            System.out.println("1. Modificar nombre de Mascota.");
            System.out.println("2. Modificar número de chip de Mascota.");
            System.out.println("3. Modificar especie de Mascota.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    System.out.println("Introduce el DNI del dueño de la mascota a la que quieres cambiar el nombre:");
                    String dniDuenoCambioNombre = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniDuenoCambioNombre)){
                        Mascota mascotaAModificar = h.elegirMascota(dniDuenoCambioNombre);
                        if (mascotaAModificar!=null) {
                            String nuevoNombre;
                            do {
                                System.out.println("Introduce el nuevo nombre para " + mascotaAModificar.getNombre() + ".");
                                nuevoNombre = sc.nextLine().trim();
                                if (nuevoNombre.length() > 20) {
                                    System.out.println("El nuevo nombre no puede tener mas de 20 caracteres.");
                                }
                            } while (nuevoNombre.length() > 20);
                            mascotaDao.actualizarNombreMascota(mascotaAModificar.getIdMascota(), nuevoNombre);
                        }
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniDuenoCambioNombre + ".");
                    }
                    break;
                case 2:
                    System.out.println("Introduce el DNI del dueño de la mascota a la que quieres cambiar el número de chip:");
                    String dniDuenoCambioChip = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniDuenoCambioChip)){
                        Mascota mascotaAModificar = h.elegirMascota(dniDuenoCambioChip);
                        if (mascotaAModificar!=null) {
                            String nuevoNumeroChip;
                            do {
                                System.out.println("Introduce el nuevo número de chip para " + mascotaAModificar.getNombre() + ".");
                                nuevoNumeroChip = sc.nextLine().trim();
                                if (mascotaDao.existeNumeroChip(nuevoNumeroChip)) {
                                    System.out.println("Ya existe una mascota con el número de chip " + nuevoNumeroChip + ".");
                                }
                                if (nuevoNumeroChip.length() > 15){
                                    System.out.println("El nuevo número de chip no puede tener mas de 15 caracteres.");
                                }
                            } while (mascotaDao.existeNumeroChip(nuevoNumeroChip) || nuevoNumeroChip.length() > 15);
                            mascotaDao.actualizarNumeroChipMascota(mascotaAModificar.getIdMascota(), nuevoNumeroChip);
                        }
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniDuenoCambioChip + ".");
                    }
                    break;
                case 3:
                    System.out.println("Introduce el DNI del dueño de la mascota a la que quieres cambiar la especie:");
                    String dniDuenoCambioEspecie = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniDuenoCambioEspecie)){
                        Mascota mascotaAModificar = h.elegirMascota(dniDuenoCambioEspecie);
                        if (mascotaAModificar!=null) {
                            String nuevaEspecie;
                            do {
                                System.out.println("Introduce la nueva especie para " + mascotaAModificar.getNombre() + ".");
                                nuevaEspecie = sc.nextLine().trim();
                                if (nuevaEspecie.length() > 50){
                                    System.out.println("La nueva especie no puede tener mas de 50 caracteres.");
                                }
                            } while (nuevaEspecie.length() > 50);
                            mascotaDao.actualizarEspecieMascota(mascotaAModificar.getIdMascota(), nuevaEspecie);
                        }
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniDuenoCambioEspecie + ".");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de modificación de Mascota.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuGestionarVeterinarios() {
        int opcion = -1;

        do{
            System.out.println("-----GESTIÓN VETERINARIOS-----");
            System.out.println("1. Ver todos los Veterinarios.");
            System.out.println("2. Crear nuevo Veterinario.");
            System.out.println("3. Modificar Veterinario.");
            System.out.println("4. Borrar Veterinario.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    List<Veterinario> veterinarios = veterinarioDao.consultarVeterinarios();

                    for (Veterinario veterinario : veterinarios) {
                        String mensaje = veterinario.getNombre() + ", Número de colegiado: " + veterinario.getNumeroColegiado();
                        System.out.println(mensaje);
                    }
                    break;
                case 2:
                    String nombre;
                    do {
                        System.out.println("Introduce el nombre del nuevo veterinario:");
                        nombre = sc.nextLine().trim();
                        if (nombre.length() > 100){
                            System.out.println("El nombre del veterinario no puede tener mas de 100 caracteres.");
                        }
                    } while (nombre.length() > 100);
                    String numeroColegiado;
                    do {
                        System.out.println("Introduce el número de colegiado de " + nombre + ":");
                        numeroColegiado = sc.nextLine().trim();
                        if (veterinarioDao.existeNumeroColegiado(numeroColegiado)){
                            System.out.println("Ya existe un veterinario con número de colegiado " + numeroColegiado + ".");
                        }
                        if (numeroColegiado.length() > 10) {
                            System.out.println("El número de colegiado no puede tener mas de 10 caracteres.");
                        }
                    } while (veterinarioDao.existeNumeroColegiado(numeroColegiado) || numeroColegiado.length() > 10);
                    Veterinario nuevoVeterinario = new Veterinario(nombre, numeroColegiado);
                    veterinarioDao.insertarVeterinario(nuevoVeterinario);
                    break;
                case 3:
                    menuModificarVeterinario();
                    break;
                case 4:
                    System.out.println("Introduce el número de colegiado del veterinario que quieres borrar:");
                    String numeroColegiadoBorrar = sc.nextLine().trim();
                    if (veterinarioDao.existeNumeroColegiado(numeroColegiadoBorrar)){
                        int idVeterinarioBorrar = veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiadoBorrar).getIdVeterinario();
                        veterinarioDao.eliminarVeterinario(idVeterinarioBorrar);
                    } else {
                        System.out.println("No hay ningún veterinario con número de colegiado " + numeroColegiadoBorrar + ".");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Gestión de Veterinarios.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuModificarVeterinario(){
        int opcion = -1;

        do{
            System.out.println("-----MODIFICAR VETERINARIO-----");
            System.out.println("1. Modificar nombre de Veterinario.");
            System.out.println("2. Modificar número de colegiado de Veterinario.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    System.out.println("Introduce el numero de colegiado del veterinario al que quieres cambiar el nombre:");
                    String numeroColegiadoCambiarNombre = sc.nextLine().trim();
                    if (veterinarioDao.existeNumeroColegiado(numeroColegiadoCambiarNombre)){
                        int idVeterinarioCambiarNombre = veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiadoCambiarNombre).getIdVeterinario();
                        String nuevoNombre;
                        do {
                            System.out.println("Introduce el nuevo nombre para el veterinario con número de colegiado " + numeroColegiadoCambiarNombre + ".");
                            nuevoNombre = sc.nextLine().trim();
                            if (nuevoNombre.length() > 100){
                                System.out.println("El nuevo nombre no puede tener mas de 100 caracteres.");
                            }
                        } while (nuevoNombre.length() > 100);
                        veterinarioDao.actualizarNombreVeterinario(idVeterinarioCambiarNombre, nuevoNombre);
                    } else {
                        System.out.println("No hay ningún veterinario con número de colegiado " + numeroColegiadoCambiarNombre + ".");
                    }
                    break;
                case 2:
                    System.out.println("Introduce el número de colegiado actual del veterinario al que quieres cambiar el número de colegiado:");
                    String numeroColegiadoActual = sc.nextLine().trim();
                    if (veterinarioDao.existeNumeroColegiado(numeroColegiadoActual)){
                        int idVeterinarioCambiarNumeroColegiado = veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiadoActual).getIdVeterinario();
                        String nombreVeterinario = veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiadoActual).getNombre();
                        String nuevoNumeroColegiado;
                        do {
                            System.out.println("Introduce el nuevo número de colegiado para el/la " + nombreVeterinario + ".");
                            nuevoNumeroColegiado = sc.nextLine().trim();
                            if (veterinarioDao.existeNumeroColegiado(nuevoNumeroColegiado)){
                                System.out.println("Ya existe un veterinario con número de colegiado " + nuevoNumeroColegiado + ".");
                            }
                            if(nuevoNumeroColegiado.length() > 10){
                                System.out.println("El nuevo número de colegiado no puede tener mas de 10 caracteres.");
                            }
                        } while (veterinarioDao.existeNumeroColegiado(nuevoNumeroColegiado) || nuevoNumeroColegiado.length() > 10);
                        veterinarioDao.actualizarNumeroColegiadoVeterinario(idVeterinarioCambiarNumeroColegiado, nuevoNumeroColegiado);
                    } else {
                        System.out.println("No hay ningún veterinario con número de colegiado " + numeroColegiadoActual + ".");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de modificación de Veterinario.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuGestionarTelefonos(){
        int opcion = -1;

        do{
            System.out.println("-----GESTIÓN TELÉFONOS-----");
            System.out.println("1. Crear nuevo Teléfono.");
            System.out.println("2. Modificar Teléfono.");
            System.out.println("3. Borrar Teléfono.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    String telefono;
                    do {
                        System.out.println("Introduce el nuevo número de teléfono:");
                        telefono = sc.nextLine().trim();
                        if (telefono.length() > 15){
                            System.out.println("El número de teléfono no puede tener mas de 15 caracteres.");
                        }
                    } while (telefono.length() > 15);
                    String dni;
                    do {
                        System.out.println("Introduce el DNI del dueño del teléfono:");
                        dni = sc.nextLine().trim();
                        if (!clienteDao.existeDni(dni)){
                            System.out.println("No existe ningún cliente con DNI " + dni + ".");
                        }
                    } while (!clienteDao.existeDni(dni));
                    int idCliente = clienteDao.buscarClientePorDni(dni).getIdCliente();
                    String descripcion = null;
                    String respuesta;
                    do{
                        System.out.println("¿Quieres ponerle una descripción? (Si/No)");
                        respuesta = sc.nextLine().trim();
                        if (respuesta.equalsIgnoreCase("no")){
                            descripcion = null;
                        } else if (respuesta.equalsIgnoreCase("si")) {
                            do {
                                System.out.println("Introduce la descripción:");
                                descripcion = sc.nextLine().trim();
                                if (descripcion.length() > 100){
                                    System.out.println("La descripción no puede tener mas de 100 caracteres.");
                                }
                            } while (descripcion.length() > 100);
                        } else {
                            System.out.println("No he entendido la respuesta.");
                        }
                    } while (!respuesta.equalsIgnoreCase("no") && !respuesta.equalsIgnoreCase("si"));
                    Telefono nuevoTelefono = new Telefono(idCliente, telefono, descripcion);
                    telefonoDao.insertarTelefono(nuevoTelefono);
                    break;
                case 2:
                    System.out.println("Introduce el DNI del dueño del teléfono que quieres modificar:");
                    String dniDuenoModificar = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniDuenoModificar)){
                        Telefono telefonoAModificar = h.elegirTelefono(dniDuenoModificar);
                        if (telefonoAModificar!=null) {
                            menuModificarTelefono(telefonoAModificar.getIdTelefono());
                        }
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniDuenoModificar + ".");
                    }
                    break;
                case 3:
                    System.out.println("Introduce el DNI del dueño del teléfono que quieres borrar:");
                    String dniDuenoBorrar = sc.nextLine().trim();
                    if (clienteDao.existeDni(dniDuenoBorrar)){
                        Telefono telefonoABorrar = h.elegirTelefono(dniDuenoBorrar);
                        if (telefonoABorrar!=null) {
                            telefonoDao.eliminarTelefono(telefonoABorrar.getIdTelefono());
                        }
                    } else {
                        System.out.println("No hay ningún cliente con DNI " + dniDuenoBorrar + ".");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Gestión de Teléfonos de Clientes.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuModificarTelefono(int idTelefono){
        int opcion = -1;

        do{
            System.out.println("-----MODIFICAR TELÉFONO-----");
            System.out.println("1. Modificar número de Teléfono.");
            System.out.println("2. Modificar descripción de Teléfono.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch (opcion) {
                case 1:
                    String nuevoTelefono;
                    do {
                        System.out.println("Introduce el nuevo número de Teléfono:");
                        nuevoTelefono = sc.nextLine().trim();
                        if (nuevoTelefono.length() > 15){
                            System.out.println("El nuevo número de teléfono no puede tener mas de 15 caracteres.");
                        }
                    } while (nuevoTelefono.length() > 15);
                    telefonoDao.actualizarNumero(idTelefono, nuevoTelefono);
                    break;
                case 2:
                    String nuevaDescripcion;
                    do {
                        System.out.println("Introduce la nueva descripción para el Teléfono:");
                        nuevaDescripcion = sc.nextLine().trim();
                        if (nuevaDescripcion.length() > 100){
                            System.out.println("La nueva descripción no puede tener mas de 100 caracteres.");
                        }
                    } while (nuevaDescripcion.length() > 100);
                    telefonoDao.actualizarDescripcion(idTelefono, nuevaDescripcion);
                    break;
                case 0:
                    System.out.println("Saliendo del menú de modificación de Teléfonos.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }
}
