package net.optifine.render;

import net.optifine.util.LinkedList;

public class VboRange {
    private int position = -1;
    private int size = 0;
    private LinkedList.Node<VboRange> node = new LinkedList.Node<>(this);

    public int getPosition() {
        return this.position;
    }

    public int getSize() {
        return this.size;
    }

    public int getPositionNext() {
        return this.position + this.size;
    }

    public void setPosition(int par0) {
        this.position = par0;
    }

    public void setSize(int par0) {
        this.size = par0;
    }

    public LinkedList.Node<VboRange> getNode() {
        return this.node;
    }

    public VboRange getPrev() {
        LinkedList.Node var1 = this.node.getPrev();
        return var1 == null ? null : (VboRange)var1.getItem();
    }

    public VboRange getNext() {
        LinkedList.Node var1 = this.node.getNext();
        return var1 == null ? null : (VboRange)var1.getItem();
    }

    @Override
    public String toString() {
        return "" + this.position + "/" + this.size + "/" + (this.position + this.size);
    }
}
