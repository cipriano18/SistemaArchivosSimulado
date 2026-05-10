/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author cipriano
 */
public class FileSystem {

    private SuperBlock superBlock;
    private boolean[] bitmap;
    private Inodo[] inodeTable;
    private String[] dataBlocks;

    public FileSystem(SuperBlock superBlock, boolean[] bitmap, Inodo[] inodeTable, String[] dataBlocks) {
        this.superBlock = superBlock;
        this.bitmap = bitmap;
        this.inodeTable = inodeTable;
        this.dataBlocks = dataBlocks;
    }

    public SuperBlock getSuperBlock() {
        return superBlock;
    }

    public void setSuperBlock(SuperBlock superBlock) {
        this.superBlock = superBlock;
    }

    public boolean[] getBitmap() {
        return bitmap;
    }

    public void setBitmap(boolean[] bitmap) {
        this.bitmap = bitmap;
    }

    public Inodo[] getInodeTable() {
        return inodeTable;
    }

    public void setInodeTable(Inodo[] inodeTable) {
        this.inodeTable = inodeTable;
    }

    public String[] getDataBlocks() {
        return dataBlocks;
    }

    public void setDataBlocks(String[] dataBlocks) {
        this.dataBlocks = dataBlocks;
    }
    
    
}
