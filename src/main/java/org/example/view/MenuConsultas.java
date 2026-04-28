package org.example.view;

import org.example.dao.CitaDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.MascotaDAO;
import org.example.dao.VeterinarioDAO;
import org.example.model.Cita;
import org.example.model.Mascota;
import org.example.utils.Herramientas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuConsultas {

    Scanner sc = new Scanner(System.in);
    VeterinarioDAO veterinarioDao = new VeterinarioDAO();
    MascotaDAO mascotaDao = new MascotaDAO();
    ClienteDAO clienteDao = new ClienteDAO();
    CitaDAO citaDao = new CitaDAO();
    Herramientas h = new Herramientas();

    public void menuConsultas(){
        int opcion = -1;

        do{
            System.out.println("-----CONSULTAS E HISTORIALES-----");
            System.out.println("1. Ver historiales de visitas.");
            System.out.println("2. Ver estadísticas.");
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
                    menuHistorial();
                    break;
                case 2:
                    menuEstadistica();
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Consultas.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuHistorial(){
        int opcion = -1;

        do{
            System.out.println("-----MENÚ DE HISTORIALES-----");
            System.out.println("1. Ver todas las visitas.");
            System.out.println("2. Ver visitas por Mascota.");
            System.out.println("3. Ver visitas por Cliente.");
            System.out.println("4. Ver visitas por Veterinario.");
            System.out.println("5. Ver visitas por Fecha.");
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
                    List<Cita> citas = citaDao.consultarCitas();
                    for (Cita cita : citas) {
                        String dueno = clienteDao.buscarClientePorId(mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getIdCliente()).getNombre();
                        String dni = clienteDao.buscarClientePorId(mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getIdCliente()).getDniCliente();
                        String mascota = mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getNombre();
                        String veterinario;
                        if (veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()) != null) {
                            veterinario = veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()).getNombre();
                        } else {
                            veterinario = "Sin veterinario";
                        }
                        String mensaje = cita.getFecha() + " - " + dueno + ", DNI: " + dni + " - " + mascota + " - " + veterinario + " - Motivo: " + cita.getMotivo() + ".";
                        System.out.println(mensaje);
                    }
                    break;
                case 2:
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
                                System.out.println("Se necesita una mascota para hacer la consulta.");
                                break;
                            }
                        } else {
                            System.out.println("No hay ningún cliente con DNI " + dniCliente + ".");
                        }
                    } while(!clienteDao.existeDni(dniCliente));
                    if (mascota == null) {
                        break;
                    }
                    List<Cita> citasMascota = citaDao.mostrarCitasPorIdMascota(mascota.getIdMascota());
                    if (citasMascota.isEmpty()){
                        System.out.println(mascota.getNombre() + " no tiene visitas programadas.");
                    }
                    for (Cita cita : citasMascota) {
                        String dueno = clienteDao.buscarClientePorId(mascota.getIdCliente()).getNombre();
                        String dni = clienteDao.buscarClientePorId(mascota.getIdCliente()).getDniCliente();
                        String nombreMascota = mascota.getNombre();
                        String veterinario;
                        if(veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()) != null) {
                            veterinario = veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()).getNombre();
                        } else {
                            veterinario = "Sin veterinario";
                        }
                        String mensaje = cita.getFecha() + " - " + dueno + ", DNI: " + dni + " - " + nombreMascota + " - " + veterinario + " - Motivo: " + cita.getMotivo() + ".";
                        System.out.println(mensaje);
                    }
                    break;
                case 3:
                    String dni;
                    List<Cita> citasCliente = new ArrayList<>();
                    do {
                        System.out.println("Introduce el DNI del cliente (o 0 para salir):");
                        dni = sc.nextLine().trim();
                        if (dni.equals("0")){
                            break;
                        }
                        if (clienteDao.existeDni(dni)) {
                            citasCliente = citaDao.mostrarCitasPorDniCliente(dni);
                        } else {
                            System.out.println("No hay ningún cliente con DNI " + dni + ".");
                        }
                    } while(!clienteDao.existeDni(dni));
                    if (dni.equals("0")) {
                        break;
                    }
                    if (citasCliente.isEmpty()){
                        System.out.println(clienteDao.buscarClientePorDni(dni).getNombre() + " no tiene visitas programadas.");
                    }
                    for (Cita cita : citasCliente) {
                        String dueno = clienteDao.buscarClientePorDni(dni).getNombre();
                        String nombreMascota = mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getNombre();
                        String veterinario;
                        if(veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()) != null) {
                            veterinario = veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()).getNombre();
                        } else {
                            veterinario = "Sin veterinario";
                        }
                        String mensaje = cita.getFecha() + " - " + dueno + ", DNI: " + dni + " - " + nombreMascota + " - " + veterinario + " - Motivo: " + cita.getMotivo() + ".";
                        System.out.println(mensaje);
                    }
                    break;
                case 4:
                    String numeroColegiado;
                    List<Cita> citasVeterinario = new ArrayList<>();
                    do {
                        System.out.println("Introduce el número de colegiado del veterinario (o 0 para salir):");
                        numeroColegiado = sc.nextLine().trim();
                        if (numeroColegiado.equals("0")){
                            break;
                        }
                        if (veterinarioDao.existeNumeroColegiado(numeroColegiado)) {
                            citasVeterinario = citaDao.mostrarCitasPorNumeroColegiado(numeroColegiado);
                        } else {
                            System.out.println("No hay ningún veterinario con número de colegiado " + numeroColegiado + ".");
                        }
                    } while(!veterinarioDao.existeNumeroColegiado(numeroColegiado));
                    if (numeroColegiado.equals("0")) {
                        break;
                    }
                    if (citasVeterinario.isEmpty()){
                        System.out.println(veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiado).getNombre() + " no tiene visitas programadas.");
                    }
                    for (Cita cita : citasVeterinario) {
                        String dueno = clienteDao.buscarClientePorId(mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getIdCliente()).getNombre();
                        String dniDueno = clienteDao.buscarClientePorId(mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getIdCliente()).getDniCliente();
                        String nombreMascota = mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getNombre();
                        String veterinario = veterinarioDao.buscarVeterinarioPorNumeroColegiado(numeroColegiado).getNombre();
                        String mensaje = cita.getFecha() + " - " + dueno + ", DNI: " + dniDueno + " - " + nombreMascota + " - " + veterinario + " - Motivo: " + cita.getMotivo() + ".";
                        System.out.println(mensaje);
                    }
                    break;
                case 5:
                    DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate fechaCita = null;
                    List<Cita> citasFecha = new ArrayList<>();
                    String fechaTexto;
                    do {
                        System.out.println("Introduce la fecha que quieres consultar (dd/mm/aaaa) (o 0 para salir):");
                        fechaTexto = sc.nextLine().trim();
                        if (fechaTexto.equals("0")){
                            break;
                        }
                        try{
                            fechaCita = LocalDate.parse(fechaTexto, formateador);
                        } catch (DateTimeParseException e){
                            System.out.println("La fecha introducida no es válida o no tiene el formato correcto.");
                        }
                    } while (fechaCita == null);
                    if (fechaTexto.equals("0")){
                        break;
                    }
                    citasFecha = citaDao.mostrarCitasPorFecha(fechaCita.toString());
                    if (citasFecha.isEmpty()){
                        System.out.println("No hay visitas programadas para la fecha " + fechaCita.toString() + ".");
                    }
                    for (Cita cita : citasFecha) {
                        String dueno = clienteDao.buscarClientePorId(mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getIdCliente()).getNombre();
                        String dniFecha = clienteDao.buscarClientePorId(mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getIdCliente()).getDniCliente();
                        String mascotaFecha = mascotaDao.buscarMascotaPorId(cita.getIdMascota()).getNombre();
                        String veterinario;
                        if (veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()) != null) {
                            veterinario = veterinarioDao.buscarVeterinarioPorId(cita.getIdVeterinario()).getNombre();
                        } else {
                            veterinario = "Sin veterinario";
                        }
                        String mensaje = cita.getFecha() + " - " + dueno + ", DNI: " + dniFecha + " - " + mascotaFecha + " - " + veterinario + " - Motivo: " + cita.getMotivo() + ".";
                        System.out.println(mensaje);
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Historiales.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }

    public void menuEstadistica(){
        int opcion = -1;

        do{
            System.out.println("-----MENÚ DE ESTADÍSTICAS-----");
            System.out.println("1. Ver Veterinarios con mas visitas.");
            System.out.println("2. Ver Mascotas con mas visitas.");
            System.out.println("3. Ver Clientes con mas visitas.");
            System.out.println("4. Ver Especies con mas visitas.");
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
                    List<String> rankingVeterinarios = veterinarioDao.rankingVeterinarios();
                    for (String consulta : rankingVeterinarios){
                        System.out.println(consulta);
                    }
                    break;
                case 2:
                    List<String> rankingMascotas = mascotaDao.rankingMascotas();
                    for (String consulta : rankingMascotas){
                        System.out.println(consulta);
                    }
                    break;
                case 3:
                    List<String> rankingClientes = clienteDao.rankingClientes();
                    for (String consulta : rankingClientes){
                        System.out.println(consulta);
                    }
                    break;
                case 4:
                    List<String> rankingEspecies = mascotaDao.rankingMascotasPorEspecie();
                    for (String consulta : rankingEspecies){
                        System.out.println(consulta);
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del menú de Estadísticas.");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while(opcion != 0);
    }
}