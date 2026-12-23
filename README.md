# Kata 2 - Entrada, salida y carga de datos

## Descripción

Este proyecto corresponde a la segunda kata de la asignatura Ingeniería de Software 2 de la Universidad de Las Palmas de Gran Canaria.

El objetivo de esta práctica es trabajar con la entrada y salida de datos en Java, aprendiendo a cargar información desde una fuente externa, transformarla en objetos y mostrar los resultados.

La aplicación trabaja con datos de películas obtenidos desde un dataset de IMDb. Los datos se descargan, se procesan y se convierten en objetos `Movie` para posteriormente mostrarlos por consola.

## Tecnologías utilizadas

- **Lenguaje:** Java.
- **JDK:** 25.
- **Gestor de dependencias:** Maven.
- **IDE:** IntelliJ IDEA.
- **Formato de datos:** TSV comprimido en GZIP.

## Estructura del proyecto

El proyecto está organizado en los siguientes paquetes:

```text
kata2/
├── src/
│   └── main/
│       └── java/
│           └── software/ulpgc/kata2/
│               ├── io/
│               │   ├── Main.java
│               │   ├── MovieLoader.java
│               │   └── RemoteMovieLoader.java
│               ├── model/
│               │   └── Movie.java
│               └── serializers/
│                   ├── MovieParser.java
│                   └── TsvMovieParser.java
├── .gitignore
├── pom.xml
└── README.md
```

### Clases principales

- **Main:** punto de entrada de la aplicación. Se encarga de iniciar el proceso de carga y mostrar los resultados.
- **Movie:** representa una película mediante sus atributos.
- **MovieLoader:** interfaz que define el mecanismo de carga de datos.
- **RemoteMovieLoader:** implementa la carga de datos desde una fuente remota.
- **MovieParser:** interfaz encargada de definir el proceso de conversión de datos.
- **TsvMovieParser:** transforma las filas del archivo TSV en objetos `Movie`.

## Ejecución del proyecto

El proyecto puede ejecutarse desde IntelliJ IDEA.

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/Programercoder/kata2.git
   ```

2. Abrir el proyecto desde IntelliJ IDEA.
3. Localizar la clase `Main.java`.
4. Ejecutarla para iniciar la aplicación.

La aplicación realizará la carga y el procesamiento de los datos y mostrará los resultados en la consola.

## Repetición de la kata

La práctica se ha realizado tres veces, manteniendo el mismo objetivo y siguiendo el proceso de desarrollo paso a paso en cada repetición.

Para organizar el trabajo se han utilizado tres ramas:

- **first-attemt:** primera repetición de la kata.
- **second-attempt:** segunda repetición de la kata.
- **master:** tercera repetición y versión final del proyecto.

Durante cada repetición se han realizado commits para registrar los avances y mantener constancia del proceso de desarrollo.

## Verificación

El funcionamiento de la aplicación se ha comprobado manualmente mediante su ejecución desde IntelliJ IDEA.

Se ha verificado que:

- La aplicación inicia correctamente.
- Se realiza la carga de datos desde la fuente remota.
- Los datos se procesan y se transforman en objetos `Movie`.
- Los resultados se muestran correctamente por consola.

## Vídeo explicativo

En el siguiente enlace se encuentra el vídeo explicativo de la práctica:

[Ver vídeo explicativo de la Kata 2](https://youtu.be/9pVfDWwd3Fk)
