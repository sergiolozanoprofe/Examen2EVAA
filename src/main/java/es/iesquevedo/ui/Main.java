package es.iesquevedo.ui;

import es.iesquevedo.dao.AlquilerRepository;
import es.iesquevedo.dao.CocheRepository;
import es.iesquevedo.dao.UsuarioRepository;
import es.iesquevedo.service.AlquilerService;
import es.iesquevedo.service.CocheService;
import es.iesquevedo.service.UsuarioService;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Path cochePath = Path.of("data", "coches.json");
        Path usuarioPath = Path.of("data", "usuarios.json");
        Path alquilerPath = Path.of("data", "alquileres.json");

        CocheRepository cocheRepo = new CocheRepository(cochePath);
        UsuarioRepository usuarioRepo = new UsuarioRepository(usuarioPath);
        AlquilerRepository alquilerRepo = new AlquilerRepository(alquilerPath);

        CocheService cocheService = new CocheService(cocheRepo);
        UsuarioService usuarioService = new UsuarioService(usuarioRepo);
        AlquilerService alquilerService = new AlquilerService(alquilerRepo, cocheRepo, usuarioRepo);

        ConsoleController controller =
                new ConsoleController(sc, cocheService, usuarioService, alquilerService);

        boolean running = true;
        while (running) {
            System.out.println("--- Agencia Alquiler Coches ---");
            System.out.println("1) Gestionar coches");
            System.out.println("2) Gestionar usuarios");
            System.out.println("3) Gestionar alquileres");
            System.out.println("0) Salir");
            System.out.print("Elige una opción: ");
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1" -> controller.menuCoches();
                case "2" -> controller.menuUsuarios();
                case "3" -> controller.menuAlquileres();
                case "0" -> running = false;
                default -> System.out.println("Opción no válida");
            }
        }
        System.out.println("Adiós");
    }
}
