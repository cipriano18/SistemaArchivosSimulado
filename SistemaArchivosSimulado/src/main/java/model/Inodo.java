/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author cipriano
 */
public class Inodo {

    private String fileName;
    private int fileSize;
    private int[] assignedBlocks;

    public Inodo(String fileName, int fileSize, int[] assignedBlocks) {
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.assignedBlocks = assignedBlocks;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public int[] getAssignedBlocks() {
        return assignedBlocks;
    }

    public void setAssignedBlocks(int[] assignedBlocks) {
        this.assignedBlocks = assignedBlocks;
    }

}
