package org.example.view;

import org.example.dao.CitaDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.VeterinarioDAO;
import org.example.model.Cita;
import org.example.model.Mascota;
import org.example.model.Veterinario;
import org.example.utils.Herramientas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuCitas {

    Scanner sc = new Scanner(System.in);
    ClienteDAO clienteDao = new ClienteDAO();
    VeterinarioDAO veterinarioDao = new VeterinarioDAO();
    CitaDAO citaDao = new CitaDAO();
    Herramientas h = new Herramientas();

    public void menuGestionCitas(){
        int opcion = -1;

        do{
            System.out.println("-----GESTIÓN DE CITAS-----");
            System.out.println("1. Nueva Cita.");
            System.out.println("2. Modificar Cita.");
            System.out.println("3. Cancelar Cita.");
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
                    String dniCliente;
                    Mascota mascota = null;
                    do {
                        System.out.println("Introduce el DNI del cliente dueño de la mascota (o 0 para salir):");
                        dniCliente = sc.nextLine().trim();
                        if (dniCliente.equals("0")){
                            break;
                        }
                        if (clienteDao.existeDni(dniCliente)) {
                            mascota = h.elegirMascota(dniCliente);
                            if (mascota == null) {
                                System.out.println("Se necesita una mascota para pedir cita.");
                                break;
                            }
                        } else {
                            System.out.println("No hay ningún cliente con DNI " + dniCliente + ".");
                        }
                    } while(!clienteDao.existeDni(dniCliente));
                    if (mascota == null) {
                        break;
                    }
                    String motivo;
                    do{
                        System.out.println("Introduce el motivo de la visita:");
                        motivo = sc.nextLine().trim();
                        if (motivo.length() > 100){
                            System.out.println("El motivo no puede tener mas de 100 caracteres.");
                        }
                    } while (motivo.length() > 100);
                    String numeroColegiado;
                    Veterinario veterinario = null;
                    do{
                        System.out.println("Introduce el numero de colegiado del veterinario que hará la visita (o 0 para salir):");
                        numeroColegiado = sc.nextLine().trim();
                        if (numeroColegiado.equals("0")){
                            break;
                        }
                        if(veterinarioDao.existeNumeroColegiado(numeroColegiado)){
                            veterinario = veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiado);
                        } else {
                            System.out.println("No hay ningún veterinario con número de colegiado " + numeroColegiado + ".");
                        }
                    } while (!veterinarioDao.existeNumeroColegiado(numeroColegiado));
                    if (veterinario == null){
                        break;
                    }
                    DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate fechaCita = null;
                    do {
                        System.out.println("Introduce la fecha de la cita (dd/mm/aaaa):");
                        String fechaTexto = sc.nextLine().trim();
                        try{
                            fechaCita = LocalDate.parse(fechaTexto, formateador);
                        } catch (DateTimeParseException e){
                            System.out.println("La fecha introducida no es válida o no tiene el formato correcto.");
                        }
                    } while (fechaCita == null);
                    Cita nuevaCita = new Cita(fechaCita.toString(), motivo, mascota.getIdMascota(), veterinario.getIdVeterinario());
                    citaDao.insertarCita(nuevaCita);
                    break;
                case 2:
                    String dniModificarCita;
                    Cita citaAModificar = null;
                    do {
                        System.out.println("Introduce el DNI del cliente que quiere modificar una cita: (o 0 para salir)");
                        dniModificarCita = sc.nextLine().trim();
                        if (dniModificarCita.equals("0")){
                            break;
                        }
                        if (clienteDao.existeDni(dniModificarCita)) {
                            citaAModificar = h.elegirCita(dniModificarCita);
                            if (citaAModificar == null) {
                                break;
                            }
                        } else {
                            System.out.println("No hay ningún cliente con DNI " + dniModificarCita + ".");
                        }
                    }while (!clienteDao.existeDni(dniModificarCita));
                    if (citaAModificar != null) {
                        menuModificarCita(citaAModificar);
                    }
                    break;
                case 3:
                    String dniCancelarCita;
                    Cita cita = null;
                    do {
                        System.out.println("Introduce el DNI del cliente que quiere cancelar una cita: (o 0 para salir)");
                        dniCancelarCita = sc.nextLine().trim();
                        if (dniCancelarCita.equals("0")){
                            break;
                        }
                        if (clienteDao.existeDni(dniCancelarCita)) {
                            cita = h.elegirCita(dniCancelarCita);
                            if (cita == null) {
                                break;
                            }
                            citaDao.eliminarCita(cita.getIdCita());
                        } else {
                            System.out.println("No hay ningún cliente con DNI " + dniCancelarCita + ".");
                        }
                    }while (!clienteDao.existeDni(dniCancelarCita));
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Gestión de Citas.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuModificarCita(Cita cita){
        int opcion = -1;

        do {
            System.out.println("-----MODIFICAR CITA-----");
            System.out.println("1. Modificar fecha Cita.");
            System.out.println("2. Modificar motivo Cita.");
            System.out.println("3. Modificar Veterinario Cita.");
            System.out.println("0. Atrás.");
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                opcion = -1;
            } finally {
                sc.nextLine();
            }

            switch(opcion){
                case 1:
                    DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate nuevaFecha = null;
                    do {
                        System.out.println("Introduce la fecha de la cita (dd/mm/aaaa):");
                        String fechaTexto = sc.nextLine().trim();
                        try{
                            nuevaFecha = LocalDate.parse(fechaTexto, formateador);
                        } catch (DateTimeParseException e){
                            System.out.println("La fecha introducida no es válida o no tiene el formato correcto.");
                        }
                    } while (nuevaFecha == null);
                    citaDao.actualizarFechaCita(cita.getIdCita(), nuevaFecha.toString());
                    break;
                case 2:
                    String nuevoMotivo;
                    do{
                        System.out.println("Introduce el nuevo motivo de la cita:");
                        nuevoMotivo = sc.nextLine().trim();
                        if (nuevoMotivo.length() > 100) {
                            System.out.println("El motivo de la cita no puede tener mas de 100 caracteres.");
                        }
                    } while (nuevoMotivo.length() > 100);
                    citaDao.actualizarMotivoCita(cita.getIdCita(), nuevoMotivo);
                    break;
                case 3:
                    String nuevoNumeroColegiado;
                    Veterinario veterinario = null;
                    do{
                        System.out.println("Introduce el número de colegiado del nuevo veterinario para la cita:");
                        nuevoNumeroColegiado = sc.nextLine().trim();
                        if (veterinarioDao.existeNumeroColegiado(nuevoNumeroColegiado)){
                            veterinario = veterinarioDao.buscarVeterinarioPorNumeroColegiado(nuevoNumeroColegiado);
                        } else {
                            System.out.println("No hay ningún veterinario con número de colegiado " + nuevoNumeroColegiado + ".");
                        }
                    } while (!veterinarioDao.existeNumeroColegiado(nuevoNumeroColegiado));
                    citaDao.actualizarVeterinarioCita(cita.getIdCita(), veterinario.getIdVeterinario());
                    break;
                case 0:
                    System.out.println("Saliendo del menú de modificación de Citas.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }while (opcion != 0);
    }

}
