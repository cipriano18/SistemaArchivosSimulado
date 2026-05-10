/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.Scanner;
import service.FileSystemManager;

/**
 *
 * @author cipriano
 */
public class MenuConsola {

    private final Scanner scanner;
    private final FileSystemManager manager;

    public MenuConsola() {
        scanner = new Scanner(System.in);
        manager = new FileSystemManager();
    }

    public void showMenu() {
        int option;

        do {
            System.out.println("\n===== SISTEMA DE ARCHIVOS SIMULADO =====");
            System.out.println("1. Inicializar sistema de archivos");
            System.out.println("2. Crear archivo");
            System.out.println("3. Leer archivo");
            System.out.println("4. Eliminar archivo");
            System.out.println("5. Mostrar estado del sistema");
            System.out.println("6. Mostrar bitmap");
            System.out.println("7. Salir");

            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    manager.initializeFileSystem();
                    break;

                case 2:
                    createFileOption();
                    break;

                case 3:
                    readFileOption();
                    break;

                case 4:
                    deleteFileOption();
                    break;

                case 5:
                    manager.showFileSystemStatus();
                    break;

                case 6:
                    manager.showBitmap();
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (option != 7);
    }

    private void createFileOption() {
        System.out.print("Ingrese el nombre del archivo: ");
        String fileName = scanner.nextLine();

        System.out.print("Ingrese el contenido del archivo: ");
        String content = scanner.nextLine();

        manager.createFile(fileName, content);
    }

    private void readFileOption() {
        System.out.print("Ingrese el nombre del archivo: ");
        String fileName = scanner.nextLine();

        manager.readFile(fileName);
    }

    private void deleteFileOption() {

        System.out.print("Ingrese el nombre del archivo: ");

        String fileName = scanner.nextLine();

        manager.deleteFile(fileName);
    }
}
