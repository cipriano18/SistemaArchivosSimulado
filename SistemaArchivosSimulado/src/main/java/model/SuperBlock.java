/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author cipriano
 */
public class SuperBlock {

    private int totalBlocks;
    private int freeBlocks;
    private int blockSize;

    public SuperBlock(int totalBlocks, int freeBlocks, int blockSize) {
        this.totalBlocks = totalBlocks;
        this.freeBlocks = freeBlocks;
        this.blockSize = blockSize;
    }

    public int getTotalBlocks() {
        return totalBlocks;
    }

    public void setTotalBlocks(int totalBlocks) {
        this.totalBlocks = totalBlocks;
    }

    public int getFreeBlocks() {
        return freeBlocks;
    }

    public void setFreeBlocks(int freeBlocks) {
        this.freeBlocks = freeBlocks;
    }

    public int getBlockSize() {
        return blockSize;
    }

    public void setBlockSize(int blockSize) {
        this.blockSize = blockSize;
    }
    
    
}
