package net.optifine.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.optifine.render.VboRange;

public class LinkedListTest {
    public static void main(String[] par0) throws Exception {
        LinkedList var1 = new LinkedList();
        ArrayList var2 = new ArrayList();
        ArrayList var3 = new ArrayList();
        Random var4 = new Random();
        byte var5 = 100;

        for (int var6 = 0; var6 < var5; var6++) {
            VboRange var7 = new VboRange();
            var7.setPosition(var6);
            var2.add(var7);
        }

        for (int var11 = 0; var11 < 100000; var11++) {
            checkLists(var2, var3, var5);
            checkLinkedList(var1, var3.size());
            if (var11 % 5 == 0) {
                dbgLinkedList(var1);
            }

            if (var4.nextBoolean()) {
                if (!var2.isEmpty()) {
                    VboRange var12 = (VboRange)var2.get(var4.nextInt(var2.size()));
                    LinkedList.Node var8 = var12.getNode();
                    if (var4.nextBoolean()) {
                        var1.addFirst(var8);
                        dbg("Add first: " + var12.getPosition());
                    } else if (var4.nextBoolean()) {
                        var1.addLast(var8);
                        dbg("Add last: " + var12.getPosition());
                    } else {
                        if (var3.isEmpty()) {
                            continue;
                        }

                        VboRange var9 = (VboRange)var3.get(var4.nextInt(var3.size()));
                        LinkedList.Node var10 = var9.getNode();
                        var1.addAfter(var10, var8);
                        dbg("Add after: " + var9.getPosition() + ", " + var12.getPosition());
                    }

                    var2.remove(var12);
                    var3.add(var12);
                }
            } else if (!var3.isEmpty()) {
                VboRange var13 = (VboRange)var3.get(var4.nextInt(var3.size()));
                LinkedList.Node var14 = var13.getNode();
                var1.remove(var14);
                dbg("Remove: " + var13.getPosition());
                var3.remove(var13);
                var2.add(var13);
            }
        }
    }

    private static void dbgLinkedList(LinkedList<VboRange> par0) {
        StringBuffer var1 = new StringBuffer();
        par0.iterator().forEachRemaining(par1 -> {
            VboRange var2 = (VboRange)par1.getItem();
            if (var1.length() > 0) {
                var1.append(", ");
            }

            var1.append(var2.getPosition());
        });
        dbg("List: " + var1);
    }

    private static void checkLinkedList(LinkedList<VboRange> par0, int par1) {
        if (par0.getSize() != par1) {
            throw new RuntimeException("Wrong size, linked: " + par0.getSize() + ", used: " + par1);
        }

        int var2 = 0;

        for (LinkedList.Node var3 = par0.getFirst(); var3 != null; var3 = var3.getNext()) {
            var2++;
        }

        if (par0.getSize() != var2) {
            throw new RuntimeException("Wrong count, linked: " + par0.getSize() + ", count: " + var2);
        }

        int var5 = 0;

        for (LinkedList.Node var4 = par0.getLast(); var4 != null; var4 = var4.getPrev()) {
            var5++;
        }

        if (par0.getSize() != var5) {
            throw new RuntimeException("Wrong count back, linked: " + par0.getSize() + ", count: " + var5);
        }
    }

    private static void checkLists(List<VboRange> par0, List<VboRange> par1, int par2) {
        int var3 = par0.size() + par1.size();
        if (var3 != par2) {
            throw new RuntimeException("Total size: " + var3);
        }
    }

    private static void dbg(String par0) {
        System.out.println(par0);
    }
}
