package org.arsw;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Lector de URLs (java.net.URL) ===");
        System.out.println("Ingrese una URL para ver sus partes. Escriba 'salir' para terminar.");
        while (true) {
            System.out.printf("\nURL (ejemplo: %s): ", "https://example.com:443/ruta/archivo?x=1#seccion");
            String urlText = sc.nextLine().trim();
            if (urlText.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }
            try {
                URL url = new URL(urlText);
                System.out.println("\nPartes de la URL:");
                printUrlPartsConsole(url);
            } catch (MalformedURLException e) {
                System.out.println("La URL ingresada no es válida: " + e.getMessage());
            }
        }
    }

    /**
     * Logs the different components of the specified {@link URL} using the logger.
     * The following parts are printed:
     * <ul>
     *   <li>Protocol (e.g., "http", "https")</li>
     *   <li>Authority (host and port information)</li>
     *   <li>Host (domain name or IP address)</li>
     *   <li>Port (explicit port number or a message if not specified)</li>
     *   <li>Path (resource path on the server)</li>
     *   <li>Query (query string, if present)</li>
     *   <li>File (path and query string)</li>
     *   <li>Ref (fragment identifier, if present)</li>
     * </ul>
     *
     * @param url the {@link URL} whose components will be logged
     */
    private static void printUrlPartsConsole(URL url) {
        System.out.printf("  Protocolo: %s\n", n(url.getProtocol()));
        System.out.printf("  Autoridad: %s\n", n(url.getAuthority()));
        System.out.printf("  Host: %s\n", n(url.getHost()));
        System.out.printf("  Puerto: %s\n", url.getPort() == -1 ? "(sin puerto explícito)" : url.getPort());
        System.out.printf("  Path: %s\n", n(url.getPath()));
        System.out.printf("  Query: %s\n", n(url.getQuery()));
        System.out.printf("  File: %s\n", n(url.getFile()));
        System.out.printf("  Ref: %s\n", n(url.getRef()));
    }

    /**
     * Returns the input string if it is not {@code null} or empty; otherwise, returns the string "(vacío)".
     *
     * @param s the input string to check
     * @return the original string if it is not {@code null} or empty, otherwise "(vacío)"
     */
    private static String n(String s) {
        return s == null || s.isEmpty() ? "(vacío)" : s;
    }
}