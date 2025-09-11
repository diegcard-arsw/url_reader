# url_reader

Este proyecto es una aplicación de consola en Java que permite analizar y mostrar las partes de una URL usando la clase `java.net.URL`.

## ¿Qué hace?
- Solicita al usuario ingresar una URL por consola.
- Muestra las partes principales de la URL: protocolo, autoridad, host, puerto, path, query, file y ref.
- Permite analizar varias URLs en una sola ejecución.
- Finaliza al escribir `salir`.

## Requisitos
- Java 21 o superior
- Maven

## Ejecución
1. Clona el repositorio o descarga el código fuente.
2. Abre una terminal en la raíz del proyecto.
3. Ejecuta:

```powershell
mvn compile
mvn exec:java
```

## Ejemplo de uso
```
=== Lector de URLs (java.net.URL) ===
Ingrese una URL para ver sus partes. Escriba 'salir' para terminar.

URL (ejemplo: https://example.com:443/ruta/archivo?x=1#seccion): https://www.google.com/search?q=java#top

Partes de la URL:
  Protocolo: https
  Autoridad: www.google.com
  Host: www.google.com
  Puerto: (sin puerto explícito)
  Path: /search
  Query: q=java
  File: /search?q=java
  Ref: top
```

## Notas
- El constructor `URL(String)` está deprecated desde Java 20, pero se usa aquí por simplicidad.
- El código está en `src/main/java/org/arsw/Main.java`.

## Autor

- Diego Cardenas