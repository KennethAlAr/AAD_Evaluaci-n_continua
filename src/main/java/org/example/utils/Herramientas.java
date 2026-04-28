package org.example.utils;

import org.example.dao.*;
import org.example.model.Cita;
import org.example.model.Cliente;
import org.example.model.Mascota;
import org.example.model.Telefono;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Herramientas {

    Scanner sc = new Scanner(System.in);
    ClienteDAO clienteDao = new ClienteDAO();
    MascotaDAO mascotaDao = new MascotaDAO();
    TelefonoDAO telefonoDao = new TelefonoDAO();
    VeterinarioDAO veterinarioDao = new VeterinarioDAO();
    CitaDAO citaDao = new CitaDAO();

    public Mascota elegirMascota(String dniDueno) {
        Cliente cliente = clienteDao.buscarClientePorDni(dniDueno);
        List<Mascota> mascotas = mascotaDao.mostrarMascotasPorCliente(cliente.getIdCliente());
        Mascota mascotaEscogida = null;
        if (mascotas.isEmpty()) {
            System.out.println(cliente.getNombre() + " no tiene ninguna mascota a su nombre.");
            return null;
        }
        System.out.println("Mascotas de " + cliente.getNombre() + ":");
        for (Mascota m : mascotas) {
            System.out.println("ID: " + m.getIdMascota() + " - Nombre: " + m.getNombre() + " - Especie: " + m.getEspecie());
        }

        boolean idCorrecto = false;
        int idSeleccionado = -1;
        do {
            try {
                System.out.println("Introduce el ID de la mascota (o 0 para cancelar):");
                idSeleccionado = sc.nextInt();
            } catch (InputMismatchException e) {
                idSeleccionado = -1;
            } finally {
                sc.nextLine();
            }

            if (idSeleccionado == 0) {
                System.out.println("Operación cancelada.");
                return null;
            }
            for (Mascota m : mascotas) {
                if (m.getIdMascota() == idSeleccionado) {
                    mascotaEscogida = m;
                    idCorrecto = true;
                    break;
                }
            }
            if (!idCorrecto) {
                System.out.println("El ID introducido no coincide con ninguna de las mascotas de " + cliente.getNombre() + ".");
            }
        } while (!idCorrecto);

        return mascotaEscogida;
    }

    public Telefono elegirTelefono(String dniDueno){
        Cliente cliente = clienteDao.buscarClientePorDni(dniDueno);
        List <Telefono> telefonos = telefonoDao.mostrarTelefonosPorDniCliente(dniDueno);
        Telefono telefonoEscogido = null;
        if (telefonos.isEmpty()) {
            System.out.println(cliente.getNombre() + " no tiene ningún teléfono asociado.");
            return null;
        }
        System.out.println("Teléfonos de " + cliente.getNombre() + ":");
        for (Telefono t : telefonos) {
            if (t.getDescripcion()!=null) {
                System.out.println("ID: " + t.getIdTelefono() + " - Número: " + t.getNumero() + " - Descripción: " + t.getDescripcion());
            } else {
                System.out.println("ID: " + t.getIdTelefono() + " - Número: " + t.getNumero() + ".");
            }
        }

        boolean idCorrecto = false;
        int idSeleccionado = -1;

        do {
            System.out.println("Introduce el ID del teléfono (o 0 para cancelar):");
            try {
                idSeleccionado = sc.nextInt();
            } catch (InputMismatchException e) {
                idSeleccionado = -1;
            } finally {
                sc.nextLine();
            }
            if (idSeleccionado == 0) {
                System.out.println("Operación cancelada.");
                return null;
            }
            for (Telefono t : telefonos) {
                if (t.getIdTelefono() == idSeleccionado) {
                    telefonoEscogido = t;
                    idCorrecto = true;
                    break;
                }
            }

            if (!idCorrecto) {
                System.out.println("El ID introducido no coincide con ningún teléfono de " + cliente.getNombre() + ".");
            }
        } while (!idCorrecto);

        return telefonoEscogido;
    }

    public Cita elegirCita(String dniCliente){
        Cliente cliente = clienteDao.buscarClientePorDni(dniCliente);
        List <Cita> citas = citaDao.mostrarCitasPorDniCliente(dniCliente);
        Cita citaEscogida = null;
        if (citas.isEmpty()) {
            System.out.println(cliente.getNombre() + " no tiene ninguna cita asociada.");
            return null;
        }
        System.out.println("Citas de " + cliente.getNombre() + ":");
        for (Cita c : citas) {
            System.out.println("ID: " + c.getIdCita() + " - Mascota: " + mascotaDao.buscarMascotaPorId(c.getIdMascota()).getNombre()
                    + " - Veterinario/a: " + veterinarioDao.buscarVeterinarioPorId(c.getIdVeterinario()).getNombre()
                    + " - Fecha: " + c.getFecha() + ".");
        }

        boolean idCorrecto = false;
        int idSeleccionado = -1;

        do {
            System.out.println("Introduce el ID de la cita (o 0 para cancelar):");
            try {
                idSeleccionado = sc.nextInt();
            } catch (InputMismatchException e) {
                idSeleccionado = -1;
            } finally {
                sc.nextLine();
            }
            if (idSeleccionado == 0) {
                System.out.println("Operación cancelada.");
                return null;
            }
            for (Cita c : citas) {
                if (c.getIdCita() == idSeleccionado) {
                    citaEscogida = c;
                    idCorrecto = true;
                    break;
                }
            }

            if (!idCorrecto) {
                System.out.println("El ID introducido no coincide con ninguna cita de " + cliente.getNombre() + ".");
            }
        } while (!idCorrecto);

        return citaEscogida;
    }
}
