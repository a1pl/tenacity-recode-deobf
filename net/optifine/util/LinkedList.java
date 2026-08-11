package net.optifine.util;

import java.util.Iterator;

public class LinkedList<T> {
    private LinkedList.Node<T> first;
    private LinkedList.Node<T> last;
    private int size;

    public void addFirst(LinkedList.Node<T> par0) {
        this.checkNoParent(par0);
        if (this.isEmpty()) {
            this.first = par0;
            this.last = par0;
        } else {
            LinkedList.Node var2 = this.first;
            par0.setNext(var2);
            var2.setPrev(par0);
            this.first = par0;
        }

        par0.setParent(this);
        this.size++;
    }

    public void addLast(LinkedList.Node<T> par0) {
        this.checkNoParent(par0);
        if (this.isEmpty()) {
            this.first = par0;
            this.last = par0;
        } else {
            LinkedList.Node var2 = this.last;
            par0.setPrev(var2);
            var2.setNext(par0);
            this.last = par0;
        }

        par0.setParent(this);
        this.size++;
    }

    public void addAfter(LinkedList.Node<T> par0, LinkedList.Node<T> par1) {
        if (par0 == null) {
            this.addFirst(par1);
        } else if (par0 == this.last) {
            this.addLast(par1);
        } else {
            this.checkParent(par0);
            this.checkNoParent(par1);
            LinkedList.Node var3 = par0.getNext();
            par0.setNext(par1);
            par1.setPrev(par0);
            var3.setPrev(par1);
            par1.setNext(var3);
            par1.setParent(this);
            this.size++;
        }
    }

    public LinkedList.Node<T> remove(LinkedList.Node<T> par0) {
        this.checkParent(par0);
        LinkedList.Node var2 = par0.getPrev();
        LinkedList.Node var3 = par0.getNext();
        if (var2 != null) {
            var2.setNext(var3);
        } else {
            this.first = var3;
        }

        if (var3 != null) {
            var3.setPrev(var2);
        } else {
            this.last = var2;
        }

        par0.setPrev(null);
        par0.setNext(null);
        par0.setParent(null);
        this.size--;
        return par0;
    }

    public void moveAfter(LinkedList.Node<T> par0, LinkedList.Node<T> par1) {
        this.remove(par1);
        this.addAfter(par0, par1);
    }

    public boolean find(LinkedList.Node<T> par0, LinkedList.Node<T> par1, LinkedList.Node<T> par2) {
        this.checkParent(par1);
        if (par2 != null) {
            this.checkParent(par2);
        }

        LinkedList.Node var4;
        for (var4 = par1; var4 != null && var4 != par2; var4 = var4.getNext()) {
            if (var4 == par0) {
                return true;
            }
        }

        if (var4 != par2) {
            throw new IllegalArgumentException("Sublist is not linked, from: " + par1 + ", to: " + par2);
        } else {
            return false;
        }
    }

    private void checkParent(LinkedList.Node<T> par0) {
        if (par0.parent != this) {
            throw new IllegalArgumentException(
                "Node has different parent, node: " + par0 + ", parent: " + par0.parent + ", this: " + this
            );
        }
    }

    private void checkNoParent(LinkedList.Node<T> par0) {
        if (par0.parent != null) {
            throw new IllegalArgumentException(
                "Node has different parent, node: " + par0 + ", parent: " + par0.parent + ", this: " + this
            );
        }
    }

    public boolean contains(LinkedList.Node<T> par0) {
        return par0.parent == this;
    }

    public Iterator<LinkedList.Node<T>> iterator() {
        return new Iterator<LinkedList.Node<T>>() {
            LinkedList.Node<T> node = LinkedList.this.getFirst();

            @Override
            public boolean hasNext() {
                return this.node != null;
            }

            public LinkedList.Node<T> next() {
                LinkedList.Node var1 = this.node;
                if (this.node != null) {
                    this.node = this.node.next;
                }

                return var1;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("remove");
            }
        };
    }

    public LinkedList.Node<T> getFirst() {
        return this.first;
    }

    public LinkedList.Node<T> getLast() {
        return this.last;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    @Override
    public String toString() {
        StringBuffer var1 = new StringBuffer();

        for (LinkedList.Node var3 : this) {
            if (var1.length() > 0) {
                var1.append(", ");
            }

            var1.append(var3.getItem());
        }

        return "" + this.size + " [" + var1.toString() + "]";
    }

    public static class Node<T> {
        private final T item;
        private LinkedList.Node<T> prev;
        private LinkedList.Node<T> next;
        private LinkedList<T> parent;

        public Node(T par0) {
            this.item = (T)par0;
        }

        public T getItem() {
            return this.item;
        }

        public LinkedList.Node<T> getPrev() {
            return this.prev;
        }

        public LinkedList.Node<T> getNext() {
            return this.next;
        }

        private void setPrev(LinkedList.Node<T> par0) {
            this.prev = par0;
        }

        private void setNext(LinkedList.Node<T> par0) {
            this.next = par0;
        }

        private void setParent(LinkedList<T> par0) {
            this.parent = par0;
        }

        @Override
        public String toString() {
            return "" + this.item;
        }
    }
}
