/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import config.FileSystemConstants;
import java.util.ArrayList;
import java.util.List;
import model.FileSystem;
import model.SuperBlock;
import model.Inodo;

/**
 *
 * @author cipriano
 */
public class FileSystemManager {

    private FileSystem fileSystem;

    public void initializeFileSystem() {
        SuperBlock superBlock = new SuperBlock(
                FileSystemConstants.TOTAL_BLOCKS,
                FileSystemConstants.TOTAL_BLOCKS,
                FileSystemConstants.BLOCK_SIZE
        );

        boolean[] bitmap = new boolean[FileSystemConstants.TOTAL_BLOCKS];
        Inodo[] inodeTable = new Inodo[FileSystemConstants.MAX_INODES];
        String[] dataBlocks = new String[FileSystemConstants.TOTAL_BLOCKS];

        fileSystem = new FileSystem(
                superBlock,
                bitmap,
                inodeTable,
                dataBlocks
        );

        System.out.println("Sistema de archivos inicializado correctamente.");
    }

    public void createFile(String fileName, String content) {
        if (fileSystem == null) {
            System.out.println("El sistema de archivos no ha sido inicializado.");
            return;
        }

        int requiredBlocks = calculateRequiredBlocks(content);
        List<Integer> freeBlocks = findFreeBlocks(requiredBlocks);

        if (freeBlocks.size() < requiredBlocks) {
            System.out.println("No hay suficientes bloques libres.");
            return;
        }

        saveContent(content, freeBlocks);

        int[] assignedBlocks = convertToArray(freeBlocks);

        Inodo inodo = new Inodo(
                fileName,
                content.length(),
                assignedBlocks
        );

        saveInodo(inodo);

        int freeBlocksCount = fileSystem.getSuperBlock().getFreeBlocks();

        fileSystem.getSuperBlock().setFreeBlocks(
                freeBlocksCount - requiredBlocks
        );

        System.out.println("Archivo creado correctamente.");
    }

    private int calculateRequiredBlocks(String content) {
        return (int) Math.ceil(
                (double) content.length()
                / FileSystemConstants.BLOCK_SIZE
        );
    }

    private List<Integer> findFreeBlocks(int requiredBlocks) {
        List<Integer> freeBlocks = new ArrayList<>();
        boolean[] bitmap = fileSystem.getBitmap();

        for (int i = 0;
                i < bitmap.length && freeBlocks.size() < requiredBlocks;
                i++) {

            if (!bitmap[i]) {
                freeBlocks.add(i);
            }
        }

        return freeBlocks;
    }

    private void saveContent(String content, List<Integer> freeBlocks) {
        int start = 0;

        for (int blockIndex : freeBlocks) {
            int end = Math.min(
                    start + FileSystemConstants.BLOCK_SIZE,
                    content.length()
            );

            String fragment = content.substring(start, end);

            fileSystem.getDataBlocks()[blockIndex] = fragment;
            fileSystem.getBitmap()[blockIndex] = true;

            start = end;
        }
    }

    private int[] convertToArray(List<Integer> blocks) {
        int[] array = new int[blocks.size()];

        for (int i = 0; i < blocks.size(); i++) {
            array[i] = blocks.get(i);
        }

        return array;
    }

    private void saveInodo(Inodo inodo) {
        Inodo[] inodeTable = fileSystem.getInodeTable();

        for (int i = 0; i < inodeTable.length; i++) {
            if (inodeTable[i] == null) {
                inodeTable[i] = inodo;
                return;
            }
        }
    }

    public void readFile(String fileName) {

        if (fileSystem == null) {
            System.out.println("El sistema de archivos no ha sido inicializado.");
            return;
        }

        Inodo inodo = findInodoByName(fileName);

        if (inodo == null) {
            System.out.println("El archivo no existe.");
            return;
        }

        StringBuilder content = new StringBuilder();

        int[] assignedBlocks = inodo.getAssignedBlocks();

        for (int blockIndex : assignedBlocks) {

            String fragment = fileSystem.getDataBlocks()[blockIndex];

            if (fragment != null) {
                content.append(fragment);
            }
        }

        System.out.println("\n===== CONTENIDO DEL ARCHIVO =====");
        System.out.println(content);
    }

    private Inodo findInodoByName(String fileName) {

        Inodo[] inodeTable = fileSystem.getInodeTable();

        for (Inodo inodo : inodeTable) {

            if (inodo != null
                    && inodo.getFileName().equalsIgnoreCase(fileName)) {

                return inodo;
            }
        }

        return null;
    }

    public void deleteFile(String fileName) {

        if (fileSystem == null) {
            System.out.println("El sistema de archivos no ha sido inicializado.");
            return;
        }

        Inodo inodo = findInodoByName(fileName);

        if (inodo == null) {
            System.out.println("El archivo no existe.");
            return;
        }

        int[] assignedBlocks = inodo.getAssignedBlocks();

        for (int blockIndex : assignedBlocks) {
            fileSystem.getDataBlocks()[blockIndex] = null;
            fileSystem.getBitmap()[blockIndex] = false;
        }

        removeInodo(fileName);

        int freeBlocksCount = fileSystem.getSuperBlock().getFreeBlocks();

        fileSystem.getSuperBlock().setFreeBlocks(
                freeBlocksCount + assignedBlocks.length
        );

        System.out.println("Archivo eliminado correctamente.");
    }

    private void removeInodo(String fileName) {

        Inodo[] inodeTable = fileSystem.getInodeTable();

        for (int i = 0; i < inodeTable.length; i++) {

            if (inodeTable[i] != null
                    && inodeTable[i].getFileName().equalsIgnoreCase(fileName)) {

                inodeTable[i] = null;
                return;
            }
        }
    }

    public void showFileSystemStatus() {

        if (fileSystem == null) {
            System.out.println("El sistema de archivos no ha sido inicializado.");
            return;
        }

        int totalBlocks = fileSystem.getSuperBlock().getTotalBlocks();

        int freeBlocks = fileSystem.getSuperBlock().getFreeBlocks();

        int usedBlocks = totalBlocks - freeBlocks;

        System.out.println("\n===== ESTADO DEL SISTEMA =====");

        System.out.println("Total de bloques: " + totalBlocks);

        System.out.println("Bloques libres: " + freeBlocks);

        System.out.println("Bloques ocupados: " + usedBlocks);

        System.out.println(
                "Tamaño de bloque: "
                + fileSystem.getSuperBlock().getBlockSize()
                + " caracteres"
        );

        System.out.println("\n===== ARCHIVOS ALMACENADOS =====");

        Inodo[] inodeTable = fileSystem.getInodeTable();

        boolean hasFiles = false;

        for (Inodo inodo : inodeTable) {

            if (inodo != null) {

                hasFiles = true;

                System.out.println("\nArchivo: " + inodo.getFileName());

                System.out.println(
                        "Tamaño: "
                        + inodo.getFileSize()
                        + " caracteres"
                );

                System.out.print("Bloques asignados: ");

                int[] assignedBlocks = inodo.getAssignedBlocks();

                for (int i = 0; i < assignedBlocks.length; i++) {

                    System.out.print(assignedBlocks[i]);

                    if (i < assignedBlocks.length - 1) {
                        System.out.print(", ");
                    }
                }

                System.out.println();
            }
        }

        if (!hasFiles) {
            System.out.println("No hay archivos almacenados.");
        }
    }

    public void showBitmap() {

        if (fileSystem == null) {
            System.out.println("El sistema de archivos no ha sido inicializado.");
            return;
        }

        System.out.println("\n===== BITMAP DEL SISTEMA =====");

        boolean[] bitmap = fileSystem.getBitmap();

        for (int i = 0; i < bitmap.length; i++) {

            System.out.print(bitmap[i] ? "1 " : "0 ");

            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }
}
