package Biblioteca;

import java.util.Scanner;

class Libro {
    String titulo;
    String autor;
    Integer codigo;
    boolean disponible;

    public Libro(String titulo, String autor, Integer codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponible = true;
    }

    public void mostrarDatos() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Codigo: " + codigo);
        System.out.println("Disponible: " + disponible + "\n");
    }

    public void marcarPrestado() {
        disponible = false;
    }

    public void marcarDisponible() {
        disponible = true;
    }
}

class Usuario {
    String nombre;
    Integer idUsuario;
    Libro[] librosPrestados = new Libro[3];
    Integer cantidadPrestados = 0;

    public Usuario(String nombre, Integer idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
    }

    public void mostrarDatos() {
        System.out.print("Usuario: " + nombre + " (ID: " + idUsuario + ")");
        System.out.print(" | Libros prestados: ");
        for (int i = 0; i < cantidadPrestados; i++) {
            System.out.print(librosPrestados[i].titulo + " | ");
        }
        System.out.println("\n");
    }

    public boolean agregarPrestamo(Libro libroPrestado) {
        if (cantidadPrestados < 3) {
            librosPrestados[cantidadPrestados] = libroPrestado;
            cantidadPrestados++;
            return true;
        } else {
            System.out.println("El usuario ya tiene 3 libros prestados.");
            return false;
        }
    }

    public void devolverLibro(Integer codigoLibro) {
        for (Integer i = 0; i < cantidadPrestados; i++) {
            if (librosPrestados[i].codigo.equals(codigoLibro)) {
                librosPrestados[i].marcarDisponible();
                System.out.println("✅ Libro devuelto: " + librosPrestados[i].titulo);
                librosPrestados[i] = librosPrestados[cantidadPrestados - 1];
                librosPrestados[cantidadPrestados - 1] = null;
                cantidadPrestados--;
                return;
            }
        }
        System.out.println("El usuario no tiene ese libro.");
    }
}

class Biblioteca {
    Libro[] listaLibros = new Libro[10];
    Usuario[] listaUsuarios = new Usuario[5];
    Integer totalLibros = 0;
    Integer totalUsuarios = 0;

    Scanner entrada = new Scanner(System.in);

    public void registrarLibro() {
        boolean continuar = true;
        while (continuar) {
            if (totalLibros < listaLibros.length) {
                System.out.print("Título: ");
                String tituloLibro = entrada.nextLine();
                System.out.print("Autor: ");
                String autorLibro = entrada.nextLine();
                System.out.print("Código: ");
                Integer codigoLibro = entrada.nextInt();
                entrada.nextLine();

                listaLibros[totalLibros] = new Libro(tituloLibro, autorLibro, codigoLibro);
                totalLibros++;
                System.out.println("Libro registrado.\n");
            } else {
                System.out.println("No se pueden registrar más libros.");
            }
            System.out.print("¿Registrar otro libro? (true/false): ");
            continuar = entrada.nextBoolean();
            entrada.nextLine();
        }
    }

    public void registrarUsuario() {
        boolean continuar = true;
        while (continuar) {
            if (totalUsuarios < listaUsuarios.length) {
                System.out.print("Nombre: ");
                String nombreUsuario = entrada.nextLine();
                System.out.print("ID: ");
                Integer idUsuario = entrada.nextInt();
                entrada.nextLine();

                listaUsuarios[totalUsuarios] = new Usuario(nombreUsuario, idUsuario);
                totalUsuarios++;
                System.out.println("Usuario registrado.\n");
            } else {
                System.out.println("No se pueden registrar más usuarios.");
            }
            System.out.print("¿Registrar otro usuario? (true/false): ");
            continuar = entrada.nextBoolean();
            entrada.nextLine();
        }
    }

    public void prestarLibro() {
        boolean continuar = true;
        while (continuar) {
            System.out.print("ID del usuario: ");
            Integer idBuscado = entrada.nextInt();
            entrada.nextLine();
            Usuario usuarioEncontrado = buscarUsuario(idBuscado);

            if (usuarioEncontrado == null) {
                System.out.println("Usuario no encontrado.");
                return;
            }

            System.out.print("Código del libro: ");
            Integer codigoBuscado = entrada.nextInt();
            entrada.nextLine();
            Libro libroEncontrado = buscarLibro(codigoBuscado);

            if (libroEncontrado == null) {
                System.out.println("Libro no encontrado.");
            } else if (!libroEncontrado.disponible) {
                System.out.println("El libro ya está prestado.");
            } else {
                if (usuarioEncontrado.agregarPrestamo(libroEncontrado)) {
                    libroEncontrado.marcarPrestado();
                    System.out.println("Libro prestado a " + usuarioEncontrado.nombre);
                }
            }
            System.out.print("¿Prestar otro libro? (true/false): ");
            continuar = entrada.nextBoolean();
            entrada.nextLine();
        }
    }

    public void devolverLibro() {
        boolean continuar = true;
        while (continuar) {
            System.out.print("ID del usuario: ");
            Integer idBuscado = entrada.nextInt();
            entrada.nextLine();
            Usuario usuarioEncontrado = buscarUsuario(idBuscado);

            if (usuarioEncontrado == null) {
                System.out.println("Usuario no encontrado.");
                return;
            }

            System.out.print("Código del libro: ");
            Integer codigoBuscado = entrada.nextInt();
            entrada.nextLine();
            usuarioEncontrado.devolverLibro(codigoBuscado);

            System.out.print("¿Devolver otro libro? (true/false): ");
            continuar = entrada.nextBoolean();
            entrada.nextLine();
        }
    }

    public void mostrarLibrosDisponibles() {
        System.out.println("\n Libros disponibles \n");
        for (Integer i = 0; i < totalLibros; i++) {
            if (listaLibros[i].disponible) {
                listaLibros[i].mostrarDatos();
            }
        }
    }

    public void mostrarUsuarios() {
        System.out.println("\n Usuarios registrados \n");
        for (Integer i = 0; i < totalUsuarios; i++) {
            listaUsuarios[i].mostrarDatos();
        }
    }

    private Usuario buscarUsuario(int idBuscado) {
        for (Integer i = 0; i < totalUsuarios; i++) {
            if (listaUsuarios[i].idUsuario.equals(idBuscado)) {
                return listaUsuarios[i];
            }
        }
        return null;
    }

    private Libro buscarLibro(Integer codigoBuscado) {
        for (Integer i = 0; i < totalLibros; i++) {
            if (listaLibros[i].codigo.equals(codigoBuscado)) {
                return listaLibros[i];
            }
        }
        return null;
    }
}

public class GestionBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner entrada = new Scanner(System.in);
        Integer opcionElegida;

        do {
            System.out.println("\n Gestión Biblioteca \n");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar libros disponibles");
            System.out.println("6. Mostrar usuarios");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            opcionElegida = entrada.nextInt();
            entrada.nextLine();

            switch (opcionElegida) {
                case 1 -> biblioteca.registrarLibro();
                case 2 -> biblioteca.registrarUsuario();
                case 3 -> biblioteca.prestarLibro();
                case 4 -> biblioteca.devolverLibro();
                case 5 -> biblioteca.mostrarLibrosDisponibles();
                case 6 -> biblioteca.mostrarUsuarios();
            }
        } while (opcionElegida != 0);
        entrada.close();
    }
}
