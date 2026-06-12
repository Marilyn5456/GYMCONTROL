package Util;

import java.io.FileWriter;
import java.time.LocalDate;
import java.io.IOException;
import Clases.Cliente;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
public class ArchivoUtil {

    public static void guardarCliente(Cliente cliente) {

        try {
            FileWriter writer = new FileWriter("clientes.txt", true);
            writer.write(cliente.toString() + "\n");
            writer.close();

        } catch (IOException e) {
            System.out.println("Error al guardar archivo");
        }
    }

    public static String leerClientes() {

        StringBuilder datos = new StringBuilder();

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("clientes.txt"));

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(",");

                datos.append("Código: ").append(partes[0]).append("\n");
                datos.append("Nombre: ").append(partes[1]).append("\n");
                datos.append("CI: ").append(partes[2]).append("\n");
                datos.append("Teléfono: ").append(partes[3]).append("\n");
                datos.append("Membresía: ").append(partes[4]).append("\n");

                if (partes.length >= 7) {
                    datos.append("Inicio: ").append(partes[5]).append("\n");
                    datos.append("Fin: ").append(partes[6]).append("\n");
                }

                datos.append("--------------------------\n");
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return datos.toString();
    }
     
    public static boolean eliminarCliente(int codigoBuscado) {

        boolean encontrado = false;

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("clientes.txt"));

            StringBuilder nuevoContenido = new StringBuilder();
            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(",");

                int codigo = Integer.parseInt(partes[0].trim());

                if (codigo != codigoBuscado) {
                    nuevoContenido.append(linea).append("\n");
                } else {
                    encontrado = true;
                }
            }

            br.close();

            FileWriter fw = new FileWriter("clientes.txt", false);
            fw.write(nuevoContenido.toString());
            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return encontrado;
    }
}